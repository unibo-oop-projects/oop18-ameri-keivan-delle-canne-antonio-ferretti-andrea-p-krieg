package model;

import util.*;
import view.Selection;

import java.awt.geom.IllegalPathStateException;
import java.util.*;

import javax.swing.plaf.basic.BasicPanelUI;
import javax.swing.plaf.basic.BasicTabbedPaneUI;

import controller.GameRules;
import javafx.scene.control.Slider;
import javafx.util.Pair;
import model.objects.BasicPg;
import model.objects.BasicTerrain;
import model.objects.GameObject;
import model.objects.GameObjectFactory;
import model.objects.GameObjectFactoryImpl;
import model.objects.Pg;
import model.objects.Terrain;
import model.player.Player;

/**
 * the model of the game MVC.
 */
public class ModelControllerImpl implements ModelController {

    private Optional<List<Player>> players;
    private Optional<GameRules> rules;
    private final int mapSize = 15; // to be retrieved from rules

    private final Map<Coordinates, Cell> map;
    private Optional<Pair<Coordinates, GameObject>> actualSelection;
    private GameObjectFactory gameObjectFactory = new GameObjectFactoryImpl();

    /**
     * the Game constructor.
     */
    public ModelControllerImpl() {
        int maxPg = 5;
        int actual = 0;
        this.map = new HashMap<>();
        this.actualSelection = Optional.empty();
        // map size and cells content will be retrieved from rules, random won't exist
        int mapSize = this.mapSize;
        Random rand = new Random();
        for (int i = 0; i < mapSize; i++) {
            for (int j = 0; j < mapSize; j++) {
                Terrain terrain = new BasicTerrain();
                Coordinates cords = new CoordinatesImpl(i, j);
                Cell cell = new CellImpl(terrain);
                if (rand.nextBoolean() && actual < maxPg) {
                    Pg pg = new BasicPg();
                    cell.setPg(pg);
                    actual++;
                }
                this.map.put(cords, cell);
            }
        }
    }

    @Override
    public void startGame() {

    }

    @Override
    public void setPlayers(final List<Player> gamePlayers) {
        // TODO Auto-generated method stub
    }

    @Override
    public void setRules(final GameRules gameRules) {
        // TODO Auto-generated method stub
    }

    @Override
    public void selectCell(final Coordinates cords) {//TODO modify movements and attack so that thei reselect in function of where they landed
        Optional<Pg> newPg = map.get(cords).getPg();
        Terrain newTerrain = map.get(cords).getTerrain();
        Optional<Selection> newSelection = getSelection(cords);
        if (!newSelection.isPresent()) {
            setActualSelection(cords, newPg.isPresent() ? newPg.get() : newTerrain);
        } else {
            Coordinates actualCords = this.actualSelection.get().getKey();
            switch (newSelection.get()) {
            case PG:
                setActualSelection(actualCords, this.map.get(cords).getTerrain());
                break;
            case TERRAIN:
                this.actualSelection = Optional.empty();
                break;
            case MOVEMENT:
                movePg(actualCords, cords);
                this.actualSelection = Optional.empty();
                break;
            case ATTACK:
                fight(new Pair<>(actualCords, (Pg) this.actualSelection.get().getValue()),
                        new Pair<>(cords, newPg.get()));
                this.actualSelection = Optional.empty();
                break;

            default:
                throw new IllegalStateException();
            }
        }
    }

    private void setActualSelection(final Coordinates cords, final GameObject gameObject) {
        this.actualSelection = Optional.of(new Pair<>(cords, gameObject));
    }

    // TODO set this kind of utility methods as static in coordinates
    private int computeDistance(final Coordinates c1, final Coordinates c2) {
        return (int) Math.sqrt(Math.pow(c1.getX() - c2.getX(), 2) + Math.pow(c1.getY() - c2.getY(), 2));
    }

    private void movePg(final Coordinates from, final Coordinates to) {
        if (!this.map.get(from).getPg().isPresent() || this.map.get(to).getPg().isPresent()) {
            throw new IllegalArgumentException();
        }
        this.map.get(to).setPg(this.map.get(from).getPg().get());
        this.map.get(from).removePg();
    }

    // TODO iniseme a move da mettere in classe separata, per combattimento e
    // gestione azione personaggi
    private void fight(final Pair<Coordinates, Pg> attacker, final Pair<Coordinates, Pg> defender) {
        Pg defenderPg = defender.getValue();
        Pg attackerPg = attacker.getValue();
        defenderPg.takeDamage(attackerPg.getAttack());
        if (defenderPg.isDead()) {
            removePg(defender.getKey());
            if (attackerPg.moveOnKill()) {
                movePg(attacker.getKey(), defender.getKey());
            }
        } else {
            attackerPg.takeDamage(defenderPg.getAttack());
            if (attackerPg.isDead()) {
                removePg(attacker.getKey());
            }
        }
    }

    private void removePg(final Coordinates cords) {
        if (!this.map.get(cords).getPg().isPresent()) {
            throw new IllegalArgumentException();
        }
        this.map.get(cords).removePg();
    }

    @Override
    public Optional<GameObject> getPg(final Coordinates cords) {
        return this.map.get(cords).getPg().isPresent() ? Optional.of((GameObject) this.map.get(cords).getPg().get())
                : Optional.empty();
    }

    @Override
    public GameObject getTerrain(final Coordinates cords) {
        return this.map.get(cords).getTerrain();
    }

    @Override
    public Optional<Selection> getSelection(final Coordinates cords) {
        if (!this.actualSelection.isPresent() || !this.actualSelection.get().getKey().equals(cords)) {
            if (this.actualSelection.isPresent()) {
                if (isAttackCase(cords)) {
                    return Optional.of(Selection.ATTACK);
                } else if (isMovementCase(cords)) {
                    return Optional.of(Selection.MOVEMENT);
                }
            }
            return Optional.empty();
        } else {
            return Optional.of(this.actualSelection.get().getValue() instanceof Pg ? Selection.PG : Selection.TERRAIN);
        }
    }

    @Override
    public int getMapSize() {
        return this.mapSize;
    }

    private boolean isAttackCase(final Coordinates cords) {
        if (this.actualSelection.isPresent() && this.actualSelection.get().getValue() instanceof Pg
                && this.map.get(cords).getPg().isPresent()) {
            Pg selectedPg = (Pg) actualSelection.get().getValue();
            return selectedPg.isInAttackRange(computeDistance(cords, actualSelection.get().getKey()));
        }
        return false;
    }

    private boolean isMovementCase(final Coordinates cords) {
        if (this.actualSelection.isPresent() && this.actualSelection.get().getValue() instanceof Pg
                && !this.map.get(cords).getPg().isPresent()) {
            Pg selectedPg = (Pg) actualSelection.get().getValue();
            return selectedPg.isInMovementRange(computeDistance(cords, actualSelection.get().getKey()));
        }
        return false;
    }

    @Override
    public Optional<GameObject> getActualSelection() {
        return this.actualSelection.isPresent() ? Optional.of(this.actualSelection.get().getValue()) : Optional.empty();
    }

}

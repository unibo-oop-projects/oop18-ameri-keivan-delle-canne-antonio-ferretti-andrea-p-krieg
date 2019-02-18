package model;

import view.Selection;

import javafx.util.Pair;
import model.objects.BasicPg;
import model.objects.BasicTerrain;
import model.objects.GameObject;
import model.objects.Pg;
import model.objects.Terrain;
import model.player.Player;
import util.Coordinates;
import util.CoordinatesImpl;

import static util.Coordinates.distance;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

/**
 * the model of the game MVC.
 */
public class ModelControllerImpl implements ModelController {

    private final int mapSize = 15; // to be retrieved from rules

    private final Map<Coordinates, Cell> map;
    private Optional<Pair<Coordinates, GameObject>> actualSelection;

    /**
     * the Game constructor.
     */
    public ModelControllerImpl() {
        int maxPg = 200;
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

    public void nextTurn() {
        // TODO resetAllUnits(); so that they can act again
    }

    @Override
    public void setPlayers(final List<Player> gamePlayers) {
        // TODO Auto-generated method stub
    }

    @Override
    public void setRules(final GameRules gameRules) {
        // TODO Auto-generated method stub
    }

    // TODO modify movements and attack so that thei reselect in function of where
    // they landed, after movement check attack
    @Override
    public void selectCell(final Coordinates cords) {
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
                move(cords);
                break;
            case ATTACK:
                attack(cords);
                break;

            default:
                throw new IllegalStateException();
            }
        }
    }

    // TODO modificare per veicoli e attivazione terreno
    // the selected pg moves to coordinates "to"
    private void move(final Coordinates to) {
        if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Pg)) {
            throw new IllegalStateException();
        }
        Pg selectedPg = (Pg) this.actualSelection.get().getValue();
        Coordinates selectedCords = this.actualSelection.get().getKey();
        if (this.map.get(to).getPg().isPresent()) {
            throw new IllegalArgumentException();
        }
        selectedPg.move();
        replacePgOnMap(selectedCords, to);
        updatePgSelection(to, selectedPg);
    }

    // the selected pg attacks the pg on the coordinates defender.
    // attacker and defender fight, if the defender die, if the attacker moves on
    // kill it moves to the defender's position
    private void attack(final Coordinates defenderCords) {
        if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Pg)) {
            throw new IllegalStateException();
        }
        if (!this.map.get(defenderCords).getPg().isPresent()) {
            throw new IllegalArgumentException();
        }
        Pg attackerPg = (Pg) this.actualSelection.get().getValue();
        Coordinates attackerCords = this.actualSelection.get().getKey();
        Pg defenderPg = this.map.get(defenderCords).getPg().get();
        attackerPg.attack();
        defenderPg.takeDamage(attackerPg.getAttack());
        if (defenderPg.isDead()) {
            removePg(defenderCords);
            if (attackerPg.moveOnKill()) {//&& destinationCase.getTerrain.canStep(attackerPg)
                replacePgOnMap(attackerCords, defenderCords);
                updatePgSelection(defenderCords, attackerPg);
            } else {
                updatePgSelection(attackerCords, attackerPg);
            }
        } else {
            attackerPg.takeDamage(defenderPg.getAttack());
            if (attackerPg.isDead()) {
                removePg(attackerCords);
                this.actualSelection = Optional.empty();
            }
            updatePgSelection(attackerCords, attackerPg);
        }
    }

    // updates the selction of the pg after performing an action with it, if can
    // move update cords, else reset
    private void updatePgSelection(final Coordinates cords, final Pg pg) {
        if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Pg)) {
            throw new IllegalStateException();
        }
        if (!pg.canAct()) {
            this.actualSelection = Optional.empty();
        } else {
            setActualSelection(cords, pg);
        }
    }

    private void setActualSelection(final Coordinates cords, final GameObject gameObject) {
        this.actualSelection = Optional.of(new Pair<>(cords, gameObject));
    }

    // pg placed on from will be replaced in to "from" to "to"
    private void replacePgOnMap(final Coordinates from, final Coordinates to) {
        if (!this.map.get(from).getPg().isPresent() || this.map.get(to).getPg().isPresent()) {
            throw new IllegalArgumentException();
        }
        this.map.get(to).setPg(this.map.get(from).getPg().get());
        this.map.get(from).removePg();
    }

    // removes the pg on the cell in position cords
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

    // TODO da modificare
    private boolean isAttackCase(final Coordinates cords) {
        if (this.actualSelection.isPresent() && this.actualSelection.get().getValue() instanceof Pg
                && this.map.get(cords).getPg().isPresent()) {
            Pg selectedPg = (Pg) actualSelection.get().getValue();
            return selectedPg.canAttack(distance(cords, actualSelection.get().getKey()));
        }
        return false;
    }

    // TODO da modificare
    private boolean isMovementCase(final Coordinates cords) {
        if (this.actualSelection.isPresent() && this.actualSelection.get().getValue() instanceof Pg
                && !this.map.get(cords).getPg().isPresent()) {
            Pg selectedPg = (Pg) actualSelection.get().getValue();
            return selectedPg.canMove(distance(cords, actualSelection.get().getKey()));
        }
        return false;
    }

    //TODO se una di quelle a distanza 1 è movement case
    private boolean isTransitonCase(final Coordinates cords) {
        return false;
    }

    @Override
    public Optional<GameObject> getActualSelection() {
        return this.actualSelection.isPresent() ? Optional.of(this.actualSelection.get().getValue()) : Optional.empty();
    }

}

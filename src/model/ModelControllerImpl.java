package model;

import view.Selection;

import javafx.util.Pair;
import model.objects.BasicPg;
import model.objects.GameObject;
import model.objects.Pg;
import model.objects.Structure;
import model.objects.Terrain;
import model.objects.Vehicle;
import util.Coordinates;
import util.CoordinatesImpl;

import static util.Coordinates.distance;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import static util.Coordinates.sum;

/**
 * the model of the game MVC.
 */
public class ModelControllerImpl implements ModelController {

    private final int mapSize = 15; // to be retrieved from rules, won't exist

    // da fae che pg scende da veicolo dove si può muovere, se pg che era in veicolo
    // si muove scende, rifare move con grafo, rifattorizzare metodi sotto per no
    // ripetizioni
    private Optional<Pair<Coordinates, GameObject>> actualSelection;
    private final GameMap map;

    /**
     * the Game constructor.
     */
    public ModelControllerImpl() {
        int maxPg = 200;
        int actual = 0;
        this.map = new BasicGameMap(mapSize);
        this.actualSelection = Optional.empty();
        // map size and cells content will be retrieved from rules, random won't exist
        // this part --------
        int mapSize = this.mapSize;
        Random rand = new Random();
        for (int i = 0; i < mapSize; i++) {
            for (int j = 0; j < mapSize; j++) {
                Coordinates cords = new CoordinatesImpl(i, j);
                if (rand.nextBoolean() && actual < maxPg) {
                    Pg pg = new BasicPg();
                    this.map.setPg(cords, pg);
                    actual++;
                }
            }
        }
        // won't exist ----------
    }

    @Override
    public void selectCell(final Coordinates cords) {
        Optional<Pg> newPg = this.map.getPg(cords);
        Terrain newTerrain = this.map.getTerrain(cords);
        Optional<Selection> newSelection = getSelection(cords); // the one that also appears in the view
        if (!newSelection.isPresent()) {
            setActualSelection(cords, newPg.isPresent() ? newPg.get() : newTerrain);
        } else {
            switch (newSelection.get()) {
            case PG:
            case TERRAIN:
                selectNext(cords);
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

    // selects the object under the actually selected one, if the actual one is a
    // terrain(the bottom layer), actual selection is set to empty
    private void selectNext(final Coordinates cords) {
        Optional<Pg> newPg = this.map.getPg(cords);
        Optional<Structure> newStruct = this.map.getStructure(cords);
        Terrain newTerrain = this.map.getTerrain(cords);
        if (!this.actualSelection.isPresent()) {
            setActualSelection(cords,
                    newPg.isPresent() ? newPg.get() : (newStruct.isPresent() ? newStruct.get() : newTerrain));
        } else {
            GameObject actualGo = this.actualSelection.get().getValue();
            Coordinates actualCords = this.actualSelection.get().getKey();
            if (actualGo instanceof Terrain) {
                this.actualSelection = Optional.empty();
            } else if (actualGo instanceof Structure) {
                setActualSelection(cords, this.map.getTerrain(cords));
            } else if (actualGo instanceof Pg) {
                if (actualGo instanceof Vehicle) {
                    setActualSelection(cords, ((Vehicle) actualGo).getRidingPg());
                } else {
                    setActualSelection(cords,
                            this.map.getStructure(cords).isPresent() ? this.map.getStructure(cords).get()
                                    : this.map.getTerrain(cords));
                }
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
        if (this.map.getPg(to).isPresent()) {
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
        if (!this.map.getPg(defenderCords).isPresent()) {
            throw new IllegalArgumentException();
        }
        Pg attackerPg = (Pg) this.actualSelection.get().getValue();
        Coordinates attackerCords = this.actualSelection.get().getKey();
        Pg defenderPg = this.map.getPg(defenderCords).get();
        attackerPg.attack();
        defenderPg.takeDamage(attackerPg.getAttack());
        if (defenderPg.isDead()) {
            this.map.removePg(defenderCords);
            if (attackerPg.moveOnKill() && this.map.canStep(defenderCords, attackerPg)) {
                replacePgOnMap(attackerCords, defenderCords);
                updatePgSelection(defenderCords, attackerPg);
            } else {
                updatePgSelection(attackerCords, attackerPg);
            }
        } else {
            attackerPg.takeDamage(defenderPg.getAttack());
            if (attackerPg.isDead()) {
                this.map.removePg(attackerCords);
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
            setActualSelection(cords, this.map.getPg(cords).get());
        }
    }

    private void setActualSelection(final Coordinates cords, final GameObject gameObject) {
        this.actualSelection = Optional.of(new Pair<>(cords, gameObject));
    }

    // pg placed on from will be replaced in to "from" to "to"
    private void replacePgOnMap(final Coordinates from, final Coordinates to) {
        if (!this.map.getPg(from).isPresent() || this.getPg(to).isPresent()) {
            throw new IllegalArgumentException();
        }
        this.map.setPg(to, this.map.getPg(from).get());
        this.map.removePg(from);
    }

    @Override
    public Optional<Pg> getPg(final Coordinates cords) {
        return this.map.getPg(cords).isPresent() ? Optional.of(this.map.getPg(cords).get()) : Optional.empty();
    }

    @Override
    public Terrain getTerrain(final Coordinates cords) {
        return this.map.getTerrain(cords);
    }

    @Override
    public Optional<Structure> getStructure(final Coordinates cords) {
        return this.map.getPg(cords).isPresent() ? Optional.of(this.map.getStructure(cords).get()) : Optional.empty();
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
        if (validCoordinates(cords) && this.actualSelection.isPresent()
                && this.actualSelection.get().getValue() instanceof Pg && this.map.getPg(cords).isPresent()) {
            Pg selectedPg = (Pg) actualSelection.get().getValue();
            return distance(cords, actualSelection.get().getKey()) <= selectedPg.getAttackRange();
        }
        return false;
    }

    private boolean validCoordinates(final Coordinates cords) {
        return cords.getX() >= 0 && cords.getY() >= 0 && cords.getX() < this.mapSize && cords.getY() < this.mapSize;
    }

    // da fare con grafo
    private boolean isMovementCase(final Coordinates cords) {
        if (validCoordinates(cords) && this.actualSelection.isPresent()
                && this.actualSelection.get().getValue() instanceof Pg
                && this.map.canStep(cords, (Pg) this.actualSelection.get().getValue())) {
            Pg selectedPg = (Pg) actualSelection.get().getValue();
            return distance(cords, actualSelection.get().getKey()) <= selectedPg.getMovementRange();
        }
        return false;
    }

    // forse non serve
    private boolean isTransitonCase(final Coordinates cordsIn) {
        boolean ok = false;
        Coordinates cords = this.actualSelection.get().getKey();
        List<Coordinates> rangeOneCords = Arrays.asList(sum(cords, new CoordinatesImpl(1, 0)),
                Coordinates.sum(cords, new CoordinatesImpl(0, 1)), sum(cords, new CoordinatesImpl(-1, 0)),
                sum(cords, new CoordinatesImpl(0, -1)), sum(cords, new CoordinatesImpl(1, 1)),
                sum(cords, new CoordinatesImpl(-1, -1)), sum(cords, new CoordinatesImpl(1, -1)),
                sum(cords, new CoordinatesImpl(-1, 1)));
        for (Coordinates c : rangeOneCords) {// true se è una delle coordinate adiacenti ad actual Pg
            if (isMovementCase(c)) {
                ok = true;
                break;
            }
        }
        if (ok) {
            Pg pg = (Pg) this.actualSelection.get().getValue();
            return pg instanceof Vehicle && !this.map.canStep(cords, pg)
                    && this.map.canStep(cords, ((Vehicle) pg).getRidingPg());
        }
        return false;
    }

    @Override
    public Optional<GameObject> getActualSelection() {
        return this.actualSelection.isPresent() ? Optional.of(this.actualSelection.get().getValue()) : Optional.empty();
    }

}

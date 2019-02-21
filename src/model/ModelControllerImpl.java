package model;

import view.Selection;

import javafx.util.Pair;
import model.objects.Structure;
import model.objects.Vehicle;
import model.objects.BasicUnit;
import model.objects.GameObject;
import model.objects.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
import util.Coordinates;
import util.CoordinatesImpl;

import static util.Coordinates.distance;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import static util.Coordinates.sum;

/**
 * actually it's the map part of the model.
 */
public class ModelControllerImpl implements ModelController {

    private static final int MAXPG = 200;

    // da fae che unit scende da veicolo dove si può muovere, se unit che era in veicolo
    // si muove scende, rifare move con grafo, rifattorizzare metodi sotto per no
    // ripetizioni
    private Optional<Pair<Coordinates, GameObject>> actualSelection;
    private final GameMap map;
    private final GameRules rules;
    private final int mapSize = 15;
    //private final TurnManager turnManager;
    //private final List<Player> players;

    /**
     * the Game constructor.
     */
    public ModelControllerImpl() {
        int maxUnit = 200;
        int actual = 0;
        this.rules = new LastAliveGameMode();
        //this.players =    TODO will be retrieved from the selection menu
        //this.turnManager = new TurnManagerImpl(this.players);
        //this.map = new BasicGameMap(this.rules.getMapSize());
        this.map = new BasicGameMap(this.mapSize);
        this.actualSelection = Optional.empty();
        // map size and cells content will be retrieved from rules, random won't exist
        // this part --------
        //int mapSize = this.rules.getMapSize();
        Random rand = new Random();
        for (int i = 0; i < mapSize; i++) {
            for (int j = 0; j < mapSize; j++) {
                Coordinates cords = new CoordinatesImpl(i, j);
                if (rand.nextBoolean() && actual < maxUnit) {
                    Unit unit = new BasicUnit();
                    this.map.setUnit(cords, unit);
                    actual++;
                }
            }
        }
        // won't exist ----------
    }

    @Override
    public void selectCell(final Coordinates cords) {

        Optional<Unit> newUnit = this.map.getUnit(cords);
        Terrain newTerrain = this.map.getTerrain(cords);
        Optional<Selection> newSelection = getSelection(cords); // the one that also appears in the view
        if (!newSelection.isPresent()) {
            setActualSelection(cords, newUnit.isPresent() ? newUnit.get() : newTerrain);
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
        Optional<Unit> newUnit = this.map.getUnit(cords);
        Optional<Structure> newStruct = this.map.getStructure(cords);
        Terrain newTerrain = this.map.getTerrain(cords);
        if (!this.actualSelection.isPresent()) {
            setActualSelection(cords,
                    newUnit.isPresent() ? newUnit.get() : (newStruct.isPresent() ? newStruct.get() : newTerrain));
        } else {
            GameObject actualGo = this.actualSelection.get().getValue();
            Coordinates actualCords = this.actualSelection.get().getKey();
            if (actualGo instanceof Terrain) {
                this.actualSelection = Optional.empty();
            } else if (actualGo instanceof Structure) {
                setActualSelection(cords, this.map.getTerrain(cords));
            } else if (actualGo instanceof Unit) {
                if (actualGo instanceof Vehicle) {
                    setActualSelection(cords, ((Vehicle) actualGo).getRidingUnit());
                } else {
                    setActualSelection(cords,
                            this.map.getStructure(cords).isPresent() ? this.map.getStructure(cords).get()
                                    : this.map.getTerrain(cords));
                }
            }
        }
    }

    // TODO modificare per veicoli e attivazione terreno
    // the selected unit moves to coordinates "to"
    private void move(final Coordinates to) {
        if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Unit)) {
            throw new IllegalStateException();
        }
        Unit selectedUnit = (Unit) this.actualSelection.get().getValue();
        Coordinates selectedCords = this.actualSelection.get().getKey();
        if (this.map.getUnit(to).isPresent()) {
            throw new IllegalArgumentException();
        }
        selectedUnit.move();
        replaceUnitOnMap(selectedCords, to);
        updateUnitSelection(to, selectedUnit);
    }

    // the selected unit attacks the unit on the coordinates defender.
    // attacker and defender fight, if the defender die, if the attacker moves on
    // kill it moves to the defender's position
    private void attack(final Coordinates defenderCords) {
        if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Unit)) {
            throw new IllegalStateException();
        }
        if (!this.map.getUnit(defenderCords).isPresent()) {
            throw new IllegalArgumentException();
        }
        Unit attackerUnit = (Unit) this.actualSelection.get().getValue();
        Coordinates attackerCords = this.actualSelection.get().getKey();
        Unit defenderUnit = this.map.getUnit(defenderCords).get();
        attackerUnit.attack();
        defenderUnit.takeDamage(attackerUnit.getAttack());
        if (defenderUnit.isDead()) {
            this.map.removeUnit(defenderCords);
            if (attackerUnit.moveOnKill() && this.map.canStep(defenderCords, attackerUnit)) {
                replaceUnitOnMap(attackerCords, defenderCords);
                updateUnitSelection(defenderCords, attackerUnit);
            } else {
                updateUnitSelection(attackerCords, attackerUnit);
            }
        } else {
            attackerUnit.takeDamage(defenderUnit.getAttack());
            if (attackerUnit.isDead()) {
                this.map.removeUnit(attackerCords);
                this.actualSelection = Optional.empty();
            }
            updateUnitSelection(attackerCords, attackerUnit);
        }
    }

    // updates the selction of the unit after performing an action with it, if can
    // move update cords, else reset
    private void updateUnitSelection(final Coordinates cords, final Unit unit) {
        if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Unit)) {
            throw new IllegalStateException();
        }
        if (!(unit.canAttack() || unit.canMove())) {
            this.actualSelection = Optional.empty();
        } else {
            setActualSelection(cords, this.map.getUnit(cords).get());
        }
    }

    private void setActualSelection(final Coordinates cords, final GameObject gameObject) {
        this.actualSelection = Optional.of(new Pair<>(cords, gameObject));
    }

    // unit placed on from will be replaced in to "from" to "to"
    private void replaceUnitOnMap(final Coordinates from, final Coordinates to) {
        if (!this.map.getUnit(from).isPresent() || this.getUnit(to).isPresent()) {
            throw new IllegalArgumentException();
        }
        this.map.setUnit(to, this.map.getUnit(from).get());
        this.map.removeUnit(from);
    }

    @Override
    public Optional<Unit> getUnit(final Coordinates cords) {
        return this.map.getUnit(cords).isPresent() ? Optional.of(this.map.getUnit(cords).get()) : Optional.empty();
    }

    @Override
    public Terrain getTerrain(final Coordinates cords) {
        return this.map.getTerrain(cords);
    }

    @Override
    public Optional<Structure> getStructure(final Coordinates cords) {
        return this.map.getUnit(cords).isPresent() ? Optional.of(this.map.getStructure(cords).get()) : Optional.empty();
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
            return Optional.of(this.actualSelection.get().getValue() instanceof Unit ? Selection.PG : Selection.TERRAIN);
        }
    }

    @Override
    public int getMapSize() {
        //return this.rules.getMapSize();
        return this.mapSize;
    }

    // TODO da modificare
    private boolean isAttackCase(final Coordinates cords) {
        if (validCoordinates(cords) && this.actualSelection.isPresent()
                && this.actualSelection.get().getValue() instanceof Unit && this.map.getUnit(cords).isPresent()) {
            Unit selectedUnit = (Unit) actualSelection.get().getValue();
            return distance(cords, actualSelection.get().getKey()) <= selectedUnit.getAttackRange();
        }
        return false;
    }

    private boolean validCoordinates(final Coordinates cords) {
        return cords.getX() >= 0 && cords.getY() >= 0 && cords.getX() < this.getMapSize() && cords.getY() < this.getMapSize();
    }

    // da fare con grafo
    private boolean isMovementCase(final Coordinates cords) {
        if (validCoordinates(cords) && this.actualSelection.isPresent()
                && this.actualSelection.get().getValue() instanceof Unit
                && this.map.canStep(cords, (Unit) this.actualSelection.get().getValue())) {
            Unit selectedUnit = (Unit) actualSelection.get().getValue();
            return distance(cords, actualSelection.get().getKey()) <= selectedUnit.getMovementRange();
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
        for (Coordinates c : rangeOneCords) {// true se è una delle coordinate adiacenti ad actual Unit
            if (isMovementCase(c)) {
                ok = true;
                break;
            }
        }
        if (ok) {
            Unit unit = (Unit) this.actualSelection.get().getValue();
            return unit instanceof Vehicle && !this.map.canStep(cords, unit)
                    && this.map.canStep(cords, ((Vehicle) unit).getRidingUnit());
        }
        return false;
    }

    @Override
    public Optional<GameObject> getActualSelection() {
        return this.actualSelection.isPresent() ? Optional.of(this.actualSelection.get().getValue()) : Optional.empty();
    }

}

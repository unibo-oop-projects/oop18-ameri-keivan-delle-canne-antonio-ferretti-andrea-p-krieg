package model;

import javafx.util.Pair;
import model.objects.Structure;
import model.objects.Vehicle;
import model.map.GameMapFactoryImpl;
import model.map.GameMapWithCommands;
import model.objects.GameObject;
import model.objects.Terrain;
import model.objects.unit.Level1Unit;
import model.objects.unit.Unit;
import model.player.Player;
import model.player.PlayerImpl;
import model.races.HumansRace;
import model.races.Race;
import util.Coordinates;
import util.CoordinatesImpl;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;

/**
 * actually it's the map part of the model.
 */
public class ModelControllerImpl implements ModelController {

    // da fae che unit scende da veicolo dove si può muovere, se unit che era in
    // veicolo
    // si muove scende, rifare move con grafo, rifattorizzare metodi sotto per no
    // ripetizioni
    private Optional<Pair<Coordinates, GameObject>> actualSelection;
    private final GameMapWithCommands map;
    private final GameRules rules;
    private final int mapSize = 15;
    // private final TurnManager turnManager;
    // private final List<Player> players;

    /**
     * the Game constructor.
     */
    public ModelControllerImpl() {
        int maxUnit = 200;
        int actual = 0;
        this.rules = new LastAliveGameMode();
        GameMapFactoryImpl mapFactory = new GameMapFactoryImpl();
        // this.players = TODO will be retrieved from the selection menu
        // this.turnManager = new TurnManagerImpl(this.players);
        // this.map = new BasicGameMap(this.rules.getMapSize());
        this.map = mapFactory.getBasicGameMap(this.mapSize);
        this.actualSelection = Optional.empty();
        // map size and cells content will be retrieved from rules, random won't exist
        // this.mapSize = this.rules.getMapSize();
        // this part --------
        Random rand = new Random();
        for (int i = 0; i < mapSize; i++) {
            for (int j = 0; j < mapSize; j++) {
                Coordinates cords = new CoordinatesImpl(i, j);
                if (rand.nextBoolean() && actual < maxUnit) {
                    Unit unit;
                    try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.objects.unit").scan()) {
                        ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.objects.unit.Unit");
                        List<String> widgetClassNames = widgetClasses.getNames();
                        widgetClassNames.remove("model.objects.unit.UnitImpl");
                        Class<?> clazz;
                        try {
                            clazz = Class.forName(widgetClassNames.get(0));
                            Constructor<?> ctor;

                            try {
                                ctor = clazz.getConstructor(String.class);
                                try {
                                    Object object = ctor.newInstance(new Object[] { "SOLDATO" });
                                    unit = (Unit) object;
                                } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                                        | InvocationTargetException e) {
                                    throw new IllegalAccessError();
                                }
                            } catch (NoSuchMethodException | SecurityException e) {
                                throw new IllegalAccessError();

                            }
                        } catch (ClassNotFoundException e) {
                            throw new IllegalAccessError();
                        }
                    }
                    this.map.setUnit(cords, unit);
                    actual++;
                }
            }
            
        }
        // won't exist ----------
    }

    @Override
    public void selectCell(final Coordinates cords) {

        Optional<Selection> newSelection = getCaseSelection(cords); // the one that also appears in the view
        if (!newSelection.isPresent()) {
            selectNext(cords);
        } else {
            switch (newSelection.get()) {
            case UNIT:
            case STRUCTURE:
            case TERRAIN:
                selectNext(cords);
                break;
            case MOVEMENT:
                this.map.moveUnit(this.actualSelection.get().getKey(), cords);
                updateUnitSelection(cords, (Unit) this.actualSelection.get().getValue());
                break;
            case ATTACK:
                Optional<Coordinates> battleResult = this.map.makeUnitFight(this.actualSelection.get().getKey(), cords);
                if (!battleResult.isPresent()) {
                    this.actualSelection = Optional.empty();
                } else {
                    updateUnitSelection(battleResult.get(), (Unit) this.actualSelection.get().getValue());
                }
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
        if (!this.actualSelection.isPresent() || !this.actualSelection.get().getKey().equals(cords)) {
            setActualSelection(cords,
                    newUnit.isPresent() ? newUnit.get() : (newStruct.isPresent() ? newStruct.get() : newTerrain));
        } else {
            GameObject actualGo = this.actualSelection.get().getValue();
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

    @Override
    public Optional<Unit> getUnit(final Coordinates cords) {
        return this.map.getUnit(cords);
    }

    @Override
    public Terrain getTerrain(final Coordinates cords) {
        return this.map.getTerrain(cords);
    }

    @Override
    public Optional<Structure> getStructure(final Coordinates cords) {
        return this.map.getStructure(cords);
    }

    @Override
    public Optional<Selection> getCaseSelection(final Coordinates cords) {
        if (!this.actualSelection.isPresent() || !this.actualSelection.get().getKey().equals(cords)) {
            if (this.actualSelection.isPresent() && (this.actualSelection.get().getValue() instanceof Unit)) {
                if (this.map.getUnitValidAttacks(this.actualSelection.get().getKey()).contains(cords)) {
                    return Optional.of(Selection.ATTACK);
                } else if (this.map.getUnitValidMovements(this.actualSelection.get().getKey()).contains(cords)) {
                    return Optional.of(Selection.MOVEMENT);
                }
            }
            return Optional.empty();
        } else {
            return Optional
                    .of(this.actualSelection.get().getValue() instanceof Unit ? Selection.UNIT : (this.actualSelection.get().getValue() instanceof Structure ? Selection.STRUCTURE : Selection.TERRAIN));
        }
    }

    @Override
    public int getMapSize() {
        return this.mapSize;
    }

    @Override
    public Optional<GameObject> getActualSelection() {
        return this.actualSelection.isPresent() ? Optional.of(this.actualSelection.get().getValue()) : Optional.empty();
    }

}

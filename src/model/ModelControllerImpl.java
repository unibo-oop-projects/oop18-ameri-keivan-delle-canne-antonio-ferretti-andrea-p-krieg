package model;

import javafx.util.Pair;
import model.objects.structures.Capital;
import model.objects.structures.City;
import model.objects.structures.ResourceProducerScalable;
import model.objects.structures.OwnableStructure;
import model.objects.terrains.Terrain;
import model.managers.ResourceManager;
import model.managers.ResourceManagerImpl;
import model.managers.SkillTreeManager;
import model.managers.SkillTreeMenagerImpl;
import model.map.GameMapFactoryImpl;
import model.map.GameMapWithCommands;
import model.objects.GameObject;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Vehicle;
import model.player.Player;
import model.player.PlayerImpl;
import model.player.skilltree.SkillTreeAttribute;
import model.player.skilltree.UnitLevel;
import model.races.ElvesRace;
import model.races.HumansRace;
import model.races.OrcsRace;
import model.races.SkeletonsRace;
import model.resources.Resource;
import model.resources.Resources;
import model.selection.BasicGameObjectSelection;
import model.selection.BasicUnitActionSelection;
import model.selection.Selection;
import util.Coordinates;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
    private final int mapSize;
    private final TurnManager turnManager;
    private final ResourceManager resources;
    private final SkillTreeManager skillTreesManager;
    private boolean firstTurn = true;

    /**
     * the Game constructor.
     */
    public ModelControllerImpl() {
        this.rules = LastAliveGameMode.getLastAliveGameMode();
        this.mapSize = this.rules.getMapSize();
        GameMapFactoryImpl mapFactory = new GameMapFactoryImpl();
        // this.players = TODO will be retrieved from the selection menu
        final List<Player> players = new LinkedList<>();
        players.add(new PlayerImpl("Andrea", 1, new HumansRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("Kekko", 2, new OrcsRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("Antonio", 3, new ElvesRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("ScarligaMerluz", 4, new SkeletonsRace(), this.rules.generateObjective()));
        this.resources = new ResourceManagerImpl(players, this.rules.getInitialValues(), this.rules.getMaxValues());
        this.map = mapFactory.gameMapWithIslands(this.mapSize, new HashSet<>(players));
        this.turnManager = new TurnManagerImpl(players, this.map);
        this.skillTreesManager = new SkillTreeMenagerImpl(players);
        this.actualSelection = Optional.empty();
    }

    private static <X> List<X> defend(final List<X> list) {
        return new LinkedList<X>(list);
    }

    /**
     * Whenever a turn starts for a Player, some checks have to be made: - checks
     * for every ResourceProducer if it is owned by this player it has to produce
     * for him; - checks for every of his Unit if is on a Structure not owned by him
     * it has to be owned by him.
     */
    private void beginningOfTurn() {
        int cities = 0;
        final Player current = getCurrentPlayer();
        for (int i = 0; i < map.getMapSize(); i++) {
            for (int j = 0; j < map.getMapSize(); j++) {
                final Coordinates coords = new Coordinates(i, j);
                if (map.getStructure(coords).isPresent()) {
                    OwnableStructure struct = map.getStructure(coords).get();
                    if (struct.getOwner().isPresent() && struct.getOwner().get().equals(getCurrentPlayer())) {
                        if (struct instanceof ResourceProducerScalable) {
                            if (this.resources.getPlayerResourceMap(current)
                                    .get(((ResourceProducerScalable) struct).getResource())
                                    + ((ResourceProducerScalable) struct).produce() <= this.resources
                                            .getPlayerMaxResourceMap(current)
                                            .get(((ResourceProducerScalable) struct).getResource())) {
                                this.resources.increaseResource(current,
                                        ((ResourceProducerScalable) struct).getResource(),
                                        ((ResourceProducerScalable) struct).getQuantity(), 1); // TODO KEIVAN: Set
                                                                                               // the
                                                                                               // modifier based on
                                                                                               // Skilltree
                            }
                            if (((ResourceProducerScalable) struct).isOver()) {
                                map.removeStructure(coords);
                            }
                        }
                        if (struct instanceof City) {
                            cities++;
                        }
                    } else if (struct.getConqueror().isPresent()
                            && struct.getConqueror().get().equals(getCurrentPlayer())) {
                        if (map.getUnit(coords).isPresent()
                                && map.getUnit(coords).get().getOwner().get().equals(struct.getConqueror().get())) {
                            if (struct instanceof Capital) {
                                Player defeated = struct.getOwner().get();
                                this.changeOwner(defeated);
                                this.turnManager.removePlayer(defeated);
                                struct.endConquer();
                            } else {
                                if (struct instanceof City) {
                                    cities++;
                                }
                                struct.setOwner(getCurrentPlayer());
                            }
                        } else if (map.getUnit(coords).isPresent()
                                && map.getUnit(coords).get().getOwner().get().equals(getCurrentPlayer())) {
                            struct.endConquer();
                        } else {
                            struct.initiateConquer(getCurrentPlayer());
                        }
                    }
                }
                if (map.getUnit(coords).isPresent()) {
                    Unit unit = map.getUnit(coords).get();
                    if (unit.getOwner().isPresent() && unit.getOwner().get().equals(getCurrentPlayer())) {
                        unit.reset();
                    }
                }
            }
        }
        this.resources.setMax(current, cities * this.rules.getMaxValues());
    }

    private List<Unit> getAllPlayerUnit() {
        final List<Unit> unitList = new LinkedList<>();
        for (int i = 0; i < map.getMapSize(); i++) {
            for (int j = 0; j < map.getMapSize(); j++) {
                final Coordinates coords = new Coordinates(i, j);
                if (map.getUnit(coords).isPresent()) {
                    Unit unit = map.getUnit(coords).get();
                    if (unit.getOwner().isPresent() && unit.getOwner().get().equals(getCurrentPlayer())) {
                        unitList.add(unit);
                    }
                }
            }
        }
        return defend(unitList);
    }

    /**
     * @param player the player defeated from which remove the units
     */
    private void changeOwner(final Player player) {
        for (int i = 0; i < map.getMapSize(); i++) {
            for (int j = 0; j < map.getMapSize(); j++) {
                Coordinates coords = new Coordinates(i, j);
                if (map.getStructure(coords).isPresent()) {
                    OwnableStructure struct = map.getStructure(coords).get();
                    if (struct.getOwner().isPresent() && struct.getOwner().get().equals(player)) {
                        if (struct instanceof Capital) {
                            struct.removeOwner();
                        } else {
                            struct.setOwner(getCurrentPlayer());
                        }
                    }
                }
                if (map.getUnit(coords).isPresent() && map.getUnit(coords).get().getOwner().get().equals(player)) {
                    map.removeUnit(coords);
                }
            }
        }
        for (final Resource res : this.resources.getPlayerResourceMap(getCurrentPlayer()).keySet()) {
            if (!res.getName().equals("Population")) {
                this.resources.increaseResource(this.turnManager.getTurnPlayer(), res,
                        this.resources.getPlayerResourceMap(player).get(res), 1);
            }
        }
    }

    /** {@inheritDoc} **/
    @Override
    public void nextTurn() {
        if (this.firstTurn) {
            this.beginningOfTurn();
            this.actualSelection = Optional.empty();
            this.firstTurn = false;
        } else if (this.turnManager.nextTurn()) {
            System.out.println(getCurrentPlayer().getName() + " won!");
        } else {
            this.beginningOfTurn();
            this.actualSelection = Optional.empty();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public void selectCell(final Coordinates cords) {

        Optional<Selection> newSelection = getCaseSelection(cords); // the one that also appears in the
                                                                    // view
        if (!newSelection.isPresent()) {
            selectNext(cords);
        } else {
            Selection selection = newSelection.get();
            if (selection instanceof BasicGameObjectSelection) {
                selectNext(cords);
            } else if (selection instanceof BasicUnitActionSelection) {
                BasicUnitActionSelection action = (BasicUnitActionSelection) selection;
                switch (action) {
                case MOVEMENT:
                    this.map.moveUnit(this.actualSelection.get().getKey(), cords);
                    updateUnitSelection(cords, (Unit) this.actualSelection.get().getValue());
                    break;
                case ATTACK:
                    Optional<Coordinates> battleResult = this.map.makeUnitFight(this.actualSelection.get().getKey(),
                            cords);
                    if (!battleResult.isPresent()) {
                        this.actualSelection = Optional.empty();
                    } else {
                        updateUnitSelection(battleResult.get(), (Unit) this.actualSelection.get().getValue());
                    }
                    break;
                default:
                    throw new IllegalStateException();
                }
            } else {
                throw new IllegalStateException();
            }
        }

    }

    // selects the object under the actually selected one, if the actual one is a
    // terrain(the bottom layer), actual selection is set to empty
    private void selectNext(final Coordinates cords) {
        Optional<Unit> newUnit = this.map.getUnit(cords);
        Optional<OwnableStructure> newStruct = this.map.getStructure(cords);
        Terrain newTerrain = this.map.getTerrain(cords);
        if (!this.actualSelection.isPresent() || !this.actualSelection.get().getKey().equals(cords)) {
            setActualSelection(cords,
                    newUnit.isPresent() ? newUnit.get() : (newStruct.isPresent() ? newStruct.get() : newTerrain));
        } else {
            GameObject actualGo = this.actualSelection.get().getValue();
            if (actualGo instanceof Terrain) {
                this.actualSelection = Optional.empty();
            } else if (actualGo instanceof OwnableStructure) {
                setActualSelection(cords, this.map.getTerrain(cords));
            } else if (actualGo instanceof Unit) {
                if (actualGo instanceof Vehicle) {
                    setActualSelection(cords, ((Vehicle) actualGo).getPassenger().get()); // TODO controllare che non
                                                                                          // sia empty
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
        if (this.map.getUnitValidMovements(cords).isEmpty() && this.map.getUnitValidAttacks(cords).isEmpty()) {
            this.actualSelection = Optional.empty();
        } else {
            setActualSelection(cords, this.map.getUnit(cords).get());
        }
    }

    private void setActualSelection(final Coordinates cords, final GameObject gameObject) {
        this.actualSelection = Optional.of(new Pair<>(cords, gameObject));
    }

    /** {@inheritDoc} **/
    @Override
    public Optional<Unit> getUnit(final Coordinates cords) {
        return this.map.getUnit(cords);
    }

    /** {@inheritDoc} **/
    @Override
    public Terrain getTerrain(final Coordinates cords) {
        return this.map.getTerrain(cords);
    }

    /** {@inheritDoc} **/
    @Override
    public Optional<OwnableStructure> getStructure(final Coordinates cords) {
        return this.map.getStructure(cords);
    }

    // in game object fare metodo get actions, da chiamare solo se chi
    // seleziona(giocatore attuale)è proprietario, in unità attacco, in città
    // produzione, ecc
    // rework selection
    /** {@inheritDoc} **/
    @Override
    public Optional<Selection> getCaseSelection(final Coordinates cords) {
        if (!this.actualSelection.isPresent() || !this.actualSelection.get().getKey().equals(cords)) {
            if (this.actualSelection.isPresent() && (this.actualSelection.get().getValue() instanceof Unit
                    && ((Unit) this.actualSelection.get().getValue()).getOwner().get().equals(getCurrentPlayer()))) {
                if (this.map.getUnitValidAttacks(this.actualSelection.get().getKey()).contains(cords)) {
                    return Optional.of(BasicUnitActionSelection.ATTACK);
                } else if (this.map.getUnitValidMovements(this.actualSelection.get().getKey()).contains(cords)) {
                    return Optional.of(BasicUnitActionSelection.MOVEMENT);
                }
            }
            return Optional.empty();
        } else {
            return Optional.of(this.actualSelection.get().getValue() instanceof Unit ? BasicGameObjectSelection.UNIT
                    : (this.actualSelection.get().getValue() instanceof OwnableStructure
                            ? BasicGameObjectSelection.STRUCTURE
                            : BasicGameObjectSelection.TERRAIN));
        }
    }

    /** {@inheritDoc} **/
    @Override
    public int getMapSize() {
        return this.mapSize;
    }

    /** {@inheritDoc} **/
    @Override
    public Optional<GameObject> getActualSelection() {
        return this.actualSelection.isPresent() ? Optional.of(this.actualSelection.get().getValue()) : Optional.empty();
    }

    /** {@inheritDoc} **/
    @Override
    public void endGame(final Player winner) {
        // TODO Ferro: Whenever the TurnManager says that a Player has won, it has to
        // call a method that will close the current GameMap
        // and will show the winner
    }

    /*
     * AMERI.
     * 
     * probabilemente da aggiungere nell'interaccia. - fai lo scalaggio delle
     * risorse.
     */

    /** {@inheritDoc} **/
    @Override
    public List<Unit> getPossibleUnit() {
        if (!getActualSelection().isPresent() || !getActualSelection().get().getOwner().isPresent()) {
            throw new IllegalStateException();
        } else {
            final List<SkillTreeAttribute> attributes = this.skillTreesManager
                    .getAllPlayerAttributes(getCurrentPlayer());
            if (attributes.stream().filter(a -> a instanceof UnitLevel).findFirst().isPresent()) {
                return defend(((UnitLevel) (attributes.stream().filter(a -> a instanceof UnitLevel).findFirst().get()))
                        .getPossibleUnit(getCurrentPlayer()));
            } else {
                throw new IllegalStateException();
            }

        }
    }

    /** {@inheritDoc} **/
    @Override
    public void createUnitFromSelectedCity(final int unitLevel) {
        if (this.actualSelection.get().getValue() instanceof City) {
            final List<Unit> possibleUnit = getPossibleUnit();
            if (actualSelection.isPresent() && possibleUnit.size() > unitLevel) {
                this.map.setUnit(this.actualSelection.get().getKey(), possibleUnit.get(unitLevel));
                applyCost(possibleUnit.get(unitLevel).getCost());
            } else {
                throw new IllegalStateException();
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    private void applyCost(final Cost cost) {
        if (cost.getCost().isPresent()) {
            cost.getCost().get().entrySet().forEach(e -> {
                if (e.getKey().getName().equals("Population")) {
                    resources.increaseResource(getCurrentPlayer(), e.getKey(), e.getValue(), 0);
                } else {
                    resources.decreaseResource(getCurrentPlayer(), e.getKey(), e.getValue());
                }
            });
        }
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canCreate() { // TODO Ameri : SISTEMA ... PRENDI ACTUAL SELECTION
        return (actualSelection.isPresent() && getActualSelection().get().getOwner().isPresent()
                && !getUnit(actualSelection.get().getKey()).isPresent()
                && (getActualSelection().get().hasComplexDescription()
                        && getCurrentPlayer().equals(getActualSelection().get().getOwner().get())));
    }

    /** {@inheritDoc} **/
    @Override
    public boolean hasEnoughResources(final Cost cost) {
        return (!cost.getCost().isPresent() || (cost.getCost().isPresent() && cost.getCost().get().entrySet().stream()
                .filter(e -> (this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
                        .containsKey(e.getKey()))
                        && ((e.getKey().getName().equals("Population")) && (this.resources
                                .getPlayerMaxResourceMap(this.turnManager.getTurnPlayer()).get(e.getKey())
                                - this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
                                        .get(e.getKey())) >= e.getValue())
                        || (!(e.getKey().getName().equals("Population"))
                                && this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
                                        .get(e.getKey()) >= e.getValue()))
                .collect(Collectors.toList()).size() == cost.getCost().get().size()));
    }

    /** {@inheritDoc} **/
    @Override
    public List<SkillTreeAttribute> getSkillTreeUpgradableAttribute() {
        return defend(skillTreesManager.getUpgradeblePlayerAttributes(getCurrentPlayer()));
    }

    /** {@inheritDoc} **/
    @Override
    public int getSkillTreeUpgradableAttributeSize() {
        return getSkillTreeUpgradableAttribute().size();
    }

    /** {@inheritDoc} **/
    @Override
    public void upgradeAttribute(final SkillTreeAttribute attribute) {
        applyCost(attribute.getCost());
        attribute.upgrade();
    }

    /** {@inheritDoc} **/
    @Override
    public Player getCurrentPlayer() {
        final Player returnPlayer = this.turnManager.getTurnPlayer();
        return returnPlayer;
    }

    /** {@inheritDoc} **/
    @Override
    public String getPlayerInfo() {
        return this.getCurrentPlayer().getName() + "\n" + this.resources.toString(this.getCurrentPlayer());
    }

}

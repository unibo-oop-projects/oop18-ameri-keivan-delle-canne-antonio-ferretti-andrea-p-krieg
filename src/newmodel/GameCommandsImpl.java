package newmodel;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javafx.util.Pair;
import model.Cost;
import model.GameRules;
import model.LastAliveGameMode;
import model.managers.TurnManager;
import model.managers.TurnManagerImpl;
import model.managers.ResourceManager;
import model.managers.ResourceManagerImpl;
import model.managers.SkillTreeManager;
import model.managers.SkillTreeMenagerImpl;
import model.map.GameMapFactoryImpl;
import model.map.ModifiableGameMap;
import model.objects.GameObject;
<<<<<<< HEAD
import model.objects.structures.Capital;
import model.objects.structures.City;
import model.objects.structures.OwnableStructure;
import model.objects.structures.ResourceProducerScalable;
=======
import model.objects.structures.City;
>>>>>>> aee98ffb5884a05ebbc0fa4e7db2d348aacb4e96
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
import model.player.PlayerImpl;
import model.player.skilltree.SkillTreeAttribute;
import model.player.skilltree.UnitLevel;
import model.races.ElvesRace;
import model.races.HumansRace;
import model.races.OrcsRace;
import model.races.SkeletonsRace;
import model.resources.Resource;
import util.Coordinates;

public class GameCommandsImpl implements GameCommands {

    private Optional<Pair<Coordinates, GameObject>> actualSelection;
    private final GameRules rules;
    private final TurnManager turnManager;
    private final ResourceManager resources;
    private final SkillTreeManager skillTreesManager;
    private final ModifiableGameMap map;
    private boolean firstTurn = true;

//    private final ModelController model;

    /**
     * the Game constructor.
     */
    public GameCommandsImpl() {
        this.rules = LastAliveGameMode.getLastAliveGameMode();
        GameMapFactoryImpl mapFactory = new GameMapFactoryImpl();
        // this.players = TODO will be retrieved from the selection menu
        final List<Player> players = new LinkedList<>();
        players.add(new PlayerImpl("Andrea", 1, new HumansRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("Kekko", 2, new OrcsRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("Antonio", 3, new ElvesRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("ScarligaMerluz", 4, new SkeletonsRace(), this.rules.generateObjective()));
        this.skillTreesManager = new SkillTreeMenagerImpl(players);
        this.map = mapFactory.gameMapWithIslands(this.rules.getMapSize(), new HashSet<>(players),
                this.skillTreesManager);
        this.turnManager = new TurnManagerImpl(players, this.map);
        this.resources = new ResourceManagerImpl(players, this.rules.getInitialValues(), this.rules.getMaxValues());
        this.actualSelection = Optional.empty();
    }

    @Override
    public Pair<Integer, Integer> getMapSize() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Terrain getTerrain(Coordinates cords) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Optional<Structure> getStructure(Coordinates cords) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Optional<Unit> getUnit(Coordinates cords) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Map<Coordinates, List<GameObject>> toMap() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void moveUnit(Coordinates from, Coordinates to) {
        // TODO Auto-generated method stub

    }

    @Override
    public Optional<Coordinates> makeUnitFight(Coordinates attackerCords, Coordinates defenderCords) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Set<Coordinates> getValidUnitMovements(Coordinates unitCords) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Set<Coordinates> getValidUnitAttacks(Coordinates unitCords) {
        // TODO Auto-generated method stub
        return null;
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
        for (int i = 0; i < map.getMapSize().getKey(); i++) {
            for (int j = 0; j < map.getMapSize().getValue(); j++) {
                final Coordinates coords = new Coordinates(i, j);
                if (map.getStructure(coords).isPresent()) {
                    Structure struct = map.getStructure(coords).get();
                    if (struct.getOwner().isPresent()
                            && struct.getOwner().get().equals(this.turnManager.getTurnPlayer())) {
                        cities += this.consumeResourceProducers(struct, coords, cities);
                    } else if (struct instanceof OwnableStructure
                            && ((OwnableStructure) struct).getConqueror().isPresent() && ((OwnableStructure) struct)
                                    .getConqueror().get().equals(this.turnManager.getTurnPlayer())) {
                        cities += this.checkForConquer((OwnableStructure) struct, coords, cities);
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

    /**
     * @param player the player defeated from which remove the units
     */
    private void changeOwner(final Player player) {
        for (int i = 0; i < map.getMapSize().getKey(); i++) {
            for (int j = 0; j < map.getMapSize().getValue(); j++) {
                Coordinates coords = new Coordinates(i, j);
                if (map.getStructure(coords).isPresent()) {
                    Structure struct = map.getStructure(coords).get();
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
        } else if (this.turnManager.getWinner().isPresent()) {
            System.out.println(this.turnManager.getTurnPlayer().getName() + " won!");
        } else {
            this.turnManager.nextTurn();
            this.beginningOfTurn();
            this.actualSelection = Optional.empty();
        }
    }

    /**
     * @param struct the structure in this case
     * 
     * @param coords the coordinates of the case to be scanned
     * 
     * @param cities the number of cities found before this call
     * 
     * @return the new number of cities found
     */
    private int consumeResourceProducers(final Structure struct, final Coordinates coords, int cities) {
        final Player current = this.getCurrentPlayer();
        if (struct instanceof ResourceProducerScalable) {
            if (this.resources.getPlayerResourceMap(current).get(((ResourceProducerScalable) struct).getResource())
                    + ((ResourceProducerScalable) struct).produce() <= this.resources.getPlayerMaxResourceMap(current)
                            .get(((ResourceProducerScalable) struct).getResource())) {
                this.resources.increaseResource(current, ((ResourceProducerScalable) struct).getResource(),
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
        return cities;
    }

    /**
     * @param struct the structure in this case
     * 
     * @param coords the coordinates of the case to be scanned
     * 
     * @param cities the number of cities found before this call
     * 
     * @return the new number of cities found
     */
    private int checkForConquer(final OwnableStructure struct, final Coordinates coords, int cities) {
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
                struct.setOwner(this.turnManager.getTurnPlayer());
            }
        } else if (map.getUnit(coords).isPresent()
                && map.getUnit(coords).get().getOwner().get().equals(this.turnManager.getTurnPlayer())) {
            struct.endConquer();
        } else {
            struct.initiateConquer(this.turnManager.getTurnPlayer());
        }
        return cities;
    }

    @Override
    public void endGame(final Player winner) {
        // TODO Ferro: Whenever the TurnManager says that a Player has won, it has to
        // call a method that will close the current GameMap
        // and will show the winner
    }

    @Override
    public Player getCurrentPlayer() {
        return this.turnManager.getTurnPlayer();
    }

    @Override
    public String getPlayerInfo() {
        return this.getCurrentPlayer().getName() + "\n"
                + this.resources.getPlayerResourcesInfo(this.getCurrentPlayer());
    }

    /** {@inheritDoc} **/
    @Override
    public void createUnitFromCity(Unit unit, Coordinates cityPosition) {
        if (canCreateUnitFromCity(unit, cityPosition)) {
            this.map.setUnit(cityPosition, unit);
            applyCost(unit.getCost());
        } else {
            throw new IllegalStateException();
        }
    }

    @Override
    public boolean canCreateUnitFromCity(final Unit unit, final Coordinates cityPosition) {
        return verifyCity(cityPosition) 
                && ((!unit.getCost().getCost().isPresent()
                        || (unit.getCost().getCost().isPresent() && unit.getCost().getCost().get().entrySet().stream()
                        .filter(e -> (this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
                                .containsKey(e.getKey()))
                                && ((e.getKey().getName().equals("Population")) && (this.resources
                                        .getPlayerMaxResourceMap(this.turnManager.getTurnPlayer()).get(e.getKey())
                                        - this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
                                                .get(e.getKey())) >= e.getValue())
                                || (!(e.getKey().getName().equals("Population"))
                                        && this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
                                                .get(e.getKey()) >= e.getValue()))
                        .collect(Collectors.toList()).size() == cost.getCost().get().size())));
    }

    private boolean verifyCity(final Coordinates cityPosition) { //TODO: VERIFICA SE VA BENE COSi'. city posistion serve veramente??
        return this.actualSelection.get().getValue().getOwner().isPresent()
                && this.actualSelection.get().getKey().equals(cityPosition)
                && this.actualSelection.get().getValue().hasComplexDescription()
                && getCurrentPlayer().equals(this.actualSelection.get().getValue().getOwner().get());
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
    public List<Unit> getPossibleUnit() {
        final List<SkillTreeAttribute> attributes = this.skillTreesManager.getAllPlayerAttributes(getCurrentPlayer());
        if (attributes.stream().filter(a -> a instanceof UnitLevel).findFirst().isPresent()) {
            return defend(((UnitLevel) (attributes.stream().filter(a -> a instanceof UnitLevel).findFirst().get()))
                    .getPossibleUnit(getCurrentPlayer()));
        } else {
            throw new IllegalStateException();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public List<SkillTreeAttribute> getSkillTreeUpgradableAttribute() {
        return defend(skillTreesManager.getUpgradeblePlayerAttributes(getCurrentPlayer()));
    }

    /** {@inheritDoc} **/
    @Override
    public void upgradeAttribute(SkillTreeAttribute attribute) {
        if (attribute.canUpgrade()) {
            applyCost(attribute.getCost());
            attribute.upgrade();
        }
    }

}

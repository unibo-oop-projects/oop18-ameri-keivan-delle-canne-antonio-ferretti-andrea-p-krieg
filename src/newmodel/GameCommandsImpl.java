package newmodel;

import static util.AlgorithmsUtils.breadthFirstSearch;
import static util.Coordinates.distance;
import static util.Coordinates.getCoordinatesRange;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import com.google.common.graph.GraphBuilder;
import com.google.common.graph.MutableGraph;

import javafx.util.Pair;
import model.GameRules;
import model.LastAliveGameMode;
import model.TurnManager;
import model.TurnManagerImpl;
import model.managers.ResourceManager;
import model.managers.ResourceManagerImpl;
import model.managers.SkillTreeManager;
import model.managers.SkillTreeMenagerImpl;
import model.map.GameMapFactoryImpl;
import model.map.ModifiableGameMap;
import model.objects.GameObject;
import model.objects.structures.Capital;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Vehicle;
import model.player.Player;
import model.player.PlayerImpl;
import model.player.skilltree.SkillTreeAttribute;
import model.races.ElvesRace;
import model.races.HumansRace;
import model.races.OrcsRace;
import model.races.SkeletonsRace;
import util.Coordinates;

public class GameCommandsImpl implements GameCommands {

    private Optional<Pair<Coordinates, GameObject>> actualSelection;
    private final GameRules rules;
    private final TurnManager turnManager;
    private final ResourceManager resources;
    private final SkillTreeManager skillTreesManager;
    private final ModifiableGameMap map;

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

    // ---------------------------map methods-----------------------

    @Override
    public Pair<Integer, Integer> getMapSize() {
        return this.map.getMapSize();
    }

    @Override
    public Terrain getTerrain(Coordinates cords) {
        return this.map.getTerrain(cords);
    }

    @Override
    public Optional<Structure> getStructure(Coordinates cords) {
        return this.map.getStructure(cords);
    }

    @Override
    public Optional<Unit> getUnit(Coordinates cords) {
        return this.map.getUnit(cords);
    }

    @Override
    public Map<Coordinates, List<GameObject>> toMap() {
        return this.map.toMap();
    }

    // ------------------------commands for units-------------------------

    /** {@inheritDoc} **/
    @Override
    public void moveUnit(final Coordinates from, final Coordinates to) {
        if (!getValidUnitMovements(from).contains(to)) {
            throw new IllegalArgumentException();
        }
        Unit movingUnit = (Unit) this.map.getUnit(from).get();
        movingUnit.move();
        replaceUnitOnMap(from, to);
    }

    private void replaceUnitOnMap(final Coordinates from, final Coordinates to) {
        if (!this.map.getUnit(from).isPresent() || this.getUnit(to).isPresent()) {
            throw new IllegalArgumentException();
        }
        this.map.setUnit(to, this.map.getUnit(from).get());
        this.map.removeUnit(from);
    }

    /** {@inheritDoc} **/
    @Override
    public Optional<Coordinates> makeUnitFight(final Coordinates attackerCords, final Coordinates defenderCords) {
        if (!this.map.getUnit(attackerCords).isPresent() || !this.map.getUnit(defenderCords).isPresent()
                || !getValidUnitAttacks(attackerCords).contains(defenderCords)) {
            throw new IllegalArgumentException();
        }
        Unit attackerUnit = this.map.getUnit(attackerCords).get();
        Unit defenderUnit = this.map.getUnit(defenderCords).get();
        attackerUnit.attack();
        defenderUnit.takeDamage(calculateDamage(attackerCords, defenderCords));
        if (defenderUnit.isDead()) {
            this.map.removeUnit(defenderCords);
            if (attackerUnit.movesAfterKill() && getInUnitMovementReachCases(attackerCords).contains(defenderCords)) {
                replaceUnitOnMap(attackerCords, defenderCords);
                return Optional.of(defenderCords);
            }
        } else if (getInUnitAttackReachCases(defenderCords).contains(attackerCords)) {
            attackerUnit.takeDamage(calculateDamage(defenderCords, attackerCords));
            if (attackerUnit.isDead()) {
                this.map.removeUnit(attackerCords);
                return Optional.empty();
            }
        }
        return Optional.of(attackerCords);
    }

    private int calculateDamage(final Coordinates damagerUnitPosition, final Coordinates damagedUnitPosition) {
        Optional<Structure> structure = this.map.getStructure(damagedUnitPosition);
        int damage = this.map.getUnit(damagerUnitPosition).get().getStrength();
        if (structure.isPresent() && structure.get() instanceof Capital) {
            damage -= ((Capital) structure.get()).getDefenseBoost();
        }
        return damage;
    }

    /** {@inheritDoc} **/
    @Override
    public Set<Coordinates> getValidUnitAttacks(final Coordinates unitCords) {
        if (!this.map.getUnit(unitCords).isPresent()) {
            throw new IllegalArgumentException();
        }
        Unit unit = this.map.getUnit(unitCords).get();
        if (!unit.canAttack()) {
            return new HashSet<>();
        }
        return getInUnitAttackReachCases(unitCords);
    }

    private Set<Coordinates> getInUnitAttackReachCases(final Coordinates unitCords) {
        Unit unit = this.map.getUnit(unitCords).get();
        Set<Coordinates> area = getCoordinatesRange(unitCords, unit.getAttackRange(), this.map.getMapSize().getKey(),
                this.map.getMapSize().getValue());
        return area.stream().filter(
                c -> this.map.getUnit(c).isPresent() && !this.map.getUnit(c).get().getOwner().equals(unit.getOwner()))
                .collect(Collectors.toSet());
    }

    /** {@inheritDoc} **/
    @Override
    public Set<Coordinates> getValidUnitMovements(final Coordinates unitCords) {
        if (!this.map.getUnit(unitCords).isPresent()) {
            throw new IllegalArgumentException();
        }
        Unit unit = this.map.getUnit(unitCords).get();
        if (!unit.canMove()) {
            return new HashSet<>();
        }
        return getInUnitMovementReachCases(unitCords);
    }

    private Set<Coordinates> getInUnitMovementReachCases(final Coordinates unitCords) {
        Unit unit = this.map.getUnit(unitCords).get();
        Set<Coordinates> area = getCoordinatesRange(unitCords, unit.getMovementRange(), this.map.getMapSize().getKey(),
                this.map.getMapSize().getValue())
                        .stream()
                        .filter(c -> unit instanceof Vehicle
                                ? (this.map.canStep(c, unit)
                                        || this.map.canStep(c, ((Vehicle) unit).getPassenger().get()))
                                : this.map.canStep(c, unit))
                        .collect(Collectors.toSet());
        // costruire grafo basandosi su terreni calpestabili e adiacenti
        // sono coordinate adiacenti(distanza 1) e poi chiamare successors
        // partendo da strat aggiungi coorinates a distance 1 dove pg can step su mappa

        MutableGraph<Coordinates> result = GraphBuilder.undirected().build();
        result.addNode(unitCords);
        area.forEach(c -> result.addNode(c));
        result.nodes().forEach(n1 -> result.nodes().stream().filter(n2 -> distance(n1, n2) == 1)
                .forEach(n2 -> result.putEdge(n1, n2)));
        // bfs che ritorna mappa nodi distanze, la filtro e tengo solo i nodi a distanza
        // inferiore a unit movement range
        return breadthFirstSearch(unitCords, result).entrySet().stream()
                .filter(e -> e.getValue() <= unit.getMovementRange() && e.getValue() > 0).map(e -> e.getKey())
                .collect(Collectors.toSet());
    }

    // ----------methods for creation---------------------------

    @Override
    public void createUnitFromCity(Unit unit, Coordinates cityPosition) {
        // TODO Auto-generated method stub

    }

    @Override
    public boolean canCreateUnitFromCity(Unit unit, Coordinates cityPosition) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public List<Unit> getPossibleUnit() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<SkillTreeAttribute> getSkillTreeUpgradableAttribute() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean canUpgrade(SkillTreeAttribute attributeToUpgrade) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void upgradeAttribute(SkillTreeAttribute attribute) {
        // TODO Auto-generated method stub

    }

    @Override
    public void nextTurn() {
        // TODO Auto-generated method stub

    }

    @Override
    public void endGame(Player winner) {
        // TODO Auto-generated method stub

    }

    @Override
    public Player getCurrentPlayer() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String getPlayerInfo() {
        // TODO Auto-generated method stub
        return null;
    }

}

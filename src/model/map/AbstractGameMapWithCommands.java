package model.map;

import static util.Coordinates.distance;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import com.google.common.graph.GraphBuilder;
import com.google.common.graph.MutableGraph;

import javafx.util.Pair;
import model.objects.structures.Capital;
import model.objects.structures.Structure;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Vehicle;
import newmodel.GameCommands;
import util.Coordinates;
import static util.Coordinates.getCoordinatesRange;
import static util.AlgorithmsUtils.breadthFirstSearch;

/**
 * package protected.
 */
abstract class AbstractGameMapWithCommands extends AbstractGameMap implements GameCommands {

    AbstractGameMapWithCommands(final Pair<Integer, Integer> size) {
        super(size);
    }

    /** {@inheritDoc} **/
    @Override
    public void moveUnit(final Coordinates from, final Coordinates to) {
        if (!getValidUnitMovements(from).contains(to)) {
            throw new IllegalArgumentException();
        }
        Unit movingUnit = (Unit) super.getUnit(from).get();
        movingUnit.move();
        replaceUnitOnMap(from, to);
    }

    private void replaceUnitOnMap(final Coordinates from, final Coordinates to) {
        if (!super.getUnit(from).isPresent() || this.getUnit(to).isPresent()) {
            throw new IllegalArgumentException();
        }
        super.setUnit(to, super.getUnit(from).get());
        super.removeUnit(from);
    }

    /** {@inheritDoc} **/
    @Override
    public Optional<Coordinates> makeUnitFight(final Coordinates attackerCords, final Coordinates defenderCords) {
        if (!super.getUnit(attackerCords).isPresent() || !super.getUnit(defenderCords).isPresent()
                || !getValidUnitAttacks(attackerCords).contains(defenderCords)) {
            throw new IllegalArgumentException();
        }
        Unit attackerUnit = super.getUnit(attackerCords).get();
        Unit defenderUnit = super.getUnit(defenderCords).get();
        attackerUnit.attack();
        defenderUnit.takeDamage(calculateDamage(attackerCords, defenderCords));
        if (defenderUnit.isDead()) {
            super.removeUnit(defenderCords);
            if (attackerUnit.movesAfterKill() && getInUnitMovementReachCases(attackerCords).contains(defenderCords)) {
                replaceUnitOnMap(attackerCords, defenderCords);
                return Optional.of(defenderCords);
            }
        } else if (getInUnitAttackReachCases(defenderCords).contains(attackerCords)) {
            attackerUnit.takeDamage(calculateDamage(defenderCords, attackerCords));
            if (attackerUnit.isDead()) {
                super.removeUnit(attackerCords);
                return Optional.empty();
            }
        }
        return Optional.of(attackerCords);
    }

    private int calculateDamage(final Coordinates damagerUnitPosition, final Coordinates damagedUnitPosition) {
        Optional<Structure> structure = super.getStructure(damagedUnitPosition);
        int damage = super.getUnit(damagerUnitPosition).get().getStrength();
        if (structure.isPresent() && structure.get() instanceof Capital) {
            damage -= ((Capital) structure.get()).getEnemyAttackReduction();
        }
        return damage;
    }

    /** {@inheritDoc} **/
    @Override
    public Set<Coordinates> getValidUnitAttacks(final Coordinates unitCords) {
        if (!super.getUnit(unitCords).isPresent()) {
            throw new IllegalArgumentException();
        }
        Unit unit = super.getUnit(unitCords).get();
        if (!unit.canAttack()) {
            return new HashSet<>();
        }
        return getInUnitAttackReachCases(unitCords);
    }

    private Set<Coordinates> getInUnitAttackReachCases(final Coordinates unitCords) {
        Unit unit = super.getUnit(unitCords).get();
        Set<Coordinates> area = getCoordinatesRange(unitCords, unit.getAttackRange(), super.getMapSize().getKey(),
                super.getMapSize().getValue());
        return area.stream()
                .filter(c -> super.getUnit(c).isPresent() && !super.getUnit(c).get().getOwner().equals(unit.getOwner()))
                .collect(Collectors.toSet());
    }

    /** {@inheritDoc} **/
    @Override
    public Set<Coordinates> getValidUnitMovements(final Coordinates unitCords) {
        if (!super.getUnit(unitCords).isPresent()) {
            throw new IllegalArgumentException();
        }
        Unit unit = super.getUnit(unitCords).get();
        if (!unit.canMove()) {
            return new HashSet<>();
        }
        return getInUnitMovementReachCases(unitCords);
    }

    private Set<Coordinates> getInUnitMovementReachCases(final Coordinates unitCords) {
        Unit unit = super.getUnit(unitCords).get();
        Set<Coordinates> area = getCoordinatesRange(unitCords, unit.getMovementRange(), super.getMapSize().getKey(),
                super.getMapSize().getValue())
                        .stream()
                        .filter(c -> unit instanceof Vehicle
                                ? (super.canStep(c, unit) || super.canStep(c, ((Vehicle) unit).getPassenger().get()))
                                : super.canStep(c, unit))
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

}

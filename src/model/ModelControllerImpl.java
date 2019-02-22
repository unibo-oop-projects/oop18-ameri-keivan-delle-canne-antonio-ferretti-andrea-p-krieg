package model;

import view.Selection;

import javafx.util.Pair;
import model.objects.Structure;
import model.objects.Vehicle;
import model.map.BasicGameMap;
import model.map.GameMap;
import model.map.GameMapFactoryImpl;
import model.objects.BasicUnit;
import model.objects.GameObject;
import model.objects.Terrain;
import model.objects.unit.Unit;
import util.Coordinates;
import util.CoordinatesImpl;

import static util.Coordinates.distance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import javax.jws.soap.InitParam;

import com.google.common.graph.Graph;
import com.google.common.graph.GraphBuilder;
import com.google.common.graph.Graphs;
import com.google.common.graph.MutableGraph;
import com.google.common.graph.MutableValueGraph;
import com.google.common.graph.ValueGraph;
import com.google.common.graph.ValueGraphBuilder;

import static util.Coordinates.sum;

/**
 * actually it's the map part of the model.
 */
public class ModelControllerImpl implements ModelController {

    private static final int MAXPG = 200;

    // da fae che unit scende da veicolo dove si può muovere, se unit che era in
    // veicolo
    // si muove scende, rifare move con grafo, rifattorizzare metodi sotto per no
    // ripetizioni
    private Optional<Pair<Coordinates, GameObject>> actualSelection;
    private final GameMap map;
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
        // this part --------
        // int mapSize = this.rules.getMapSize();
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
            return Optional
                    .of(this.actualSelection.get().getValue() instanceof Unit ? Selection.PG : Selection.TERRAIN);
        }
    }

    @Override
    public int getMapSize() {
        // return this.rules.getMapSize();
        return this.mapSize;
    }

    // TODO da modificare
    private boolean isAttackCase(final Coordinates cords) {
        if (validCoordinates(cords) && this.actualSelection.isPresent()
                && this.actualSelection.get().getValue() instanceof Unit && this.map.getUnit(cords).isPresent()) {
            Unit selectedUnit = (Unit) actualSelection.get().getValue();
            return selectedUnit.canAttack()
                    && distance(cords, actualSelection.get().getKey()) <= selectedUnit.getAttackRange();
        }
        return false;
    }

    private boolean validCoordinates(final Coordinates cords) {
        return cords.getX() >= 0 && cords.getY() >= 0 && cords.getX() < this.getMapSize()
                && cords.getY() < this.getMapSize();
    }

    private boolean isMovementCase(final Coordinates cords) {
        if (validCoordinates(cords) && this.actualSelection.isPresent()
                && this.actualSelection.get().getValue() instanceof Unit
                && this.map.canStep(cords, (Unit) this.actualSelection.get().getValue())) {
            Unit selectedUnit = (Unit) actualSelection.get().getValue();
            return selectedUnit.canMove() && isInUnitReach(actualSelection.get().getKey(), cords);
        }
        return false;
    }

    private boolean isInUnitReach(final Coordinates unitCords, final Coordinates destination) {
        if (distance(unitCords, destination) > this.map.getUnit(unitCords).get().getMovementRange()) {
            return false;
        }

        // mettere tutte le case nel range di movimento della unit in un grafo
        // fare cammini minimi, tenere solo quelli lunghi movement range
        return getUnitMovementCases(unitCords).contains(destination);

    }

    // returns all the cords in the specified range from the specified cords
    private Set<Coordinates> getCoordinatesRange(final Coordinates cords, final int distance) {
        final Set<Coordinates> result = new HashSet<Coordinates>();
        for (int i = 1; i <= distance; i++) {
            for (int j = 1; j <= distance; j++) {
                result.add(new CoordinatesImpl(cords.getX() + j, cords.getY()));
                result.add(new CoordinatesImpl(cords.getX() - j, cords.getY()));
                result.add(new CoordinatesImpl(cords.getX(), cords.getY() - i));
                result.add(new CoordinatesImpl(cords.getX(), cords.getY() + i));
                result.add(new CoordinatesImpl(cords.getX() + j, cords.getY() + i));
                result.add(new CoordinatesImpl(cords.getX() - j, cords.getY() + i));
                result.add(new CoordinatesImpl(cords.getX() + j, cords.getY() - i));
                result.add(new CoordinatesImpl(cords.getX() - j, cords.getY() - i));
            }
        }
        return result.stream().filter(c -> this.map.getMapSize() >= c.getX() && c.getX() >= 0
                && this.map.getMapSize() >= c.getY() && c.getY() >= 0).collect(Collectors.toSet());
    }

    private Set<Coordinates> getUnitMovementCases(Coordinates unitPosition) {
        if (!this.map.getUnit(unitPosition).isPresent()) {
            throw new IllegalArgumentException();
        }
        Unit unit = this.map.getUnit(unitPosition).get();
        Set<Coordinates> area = getCoordinatesRange(unitPosition, unit.getMovementRange()).stream()
                .filter(c -> this.map.canStep(c, unit)).collect(Collectors.toSet());
        // costruire grafo basandosi su terreni calpestabili e adiacenti
        // sono coordinate adiacenti(distanza 1) e poi chiamare successors
        // partendo da strat aggiungi coorinates a distance 1 dove pg can step su mappa

        MutableGraph<Coordinates> result = GraphBuilder.undirected().build();
        result.addNode(unitPosition);
        area.forEach(c -> result.addNode(c));
        result.nodes().forEach(n1 -> result.nodes().stream().filter(n2 -> distance(n1, n2) == 1)
                .forEach(n2 -> result.putEdge(n1, n2)));
        // rimuovo nodi non raggiungibili da unit
        result.nodes().stream().filter(n -> !Graphs.reachableNodes(result, unitPosition).contains(n))
                .forEach(n -> result.removeNode(n));
        // bfs che ritorna mappa nodi distanze, la filtro e tengo solo i nodi a distanza
        // inferiore a unit movement range
        return BFS(unitPosition, result).entrySet().stream()
                .filter(e -> e.getValue() <= unit.getMovementRange() && e.getValue() > 0).map(e -> e.getKey())
                .collect(Collectors.toSet());
    }

    // prints BFS traversal from a given source start
    private <X> Map<X, Integer> BFS(X start, MutableGraph<X> graph) {
        Map<X, Integer> result = new HashMap<>();
        // Mark all the vertices as not visited(By default
        // set as false)
        Map<X, Boolean> visited = new HashMap<>();
        graph.nodes().forEach(n -> visited.put(n, false));
        // Create a queue for BFS
        LinkedList<X> queue = new LinkedList<>();

        // Mark the current node as visited and enqueue it
        visited.put(start, true);
        queue.add(start);
        result.put(start, 0);
        while (queue.size() != 0) {
            // Dequeue a vertex from queue and print it
            X actual = queue.poll();
            // Get all adjacent vertices of the dequeued vertex actual
            // If a adjacent has not been visited, then mark it
            // visited and enqueue it
            for (X node : graph.adjacentNodes(actual)) {
                if (!visited.get(node)) {
                    visited.put(node, true);
                    queue.add(node);
                    result.put(node, result.get(actual) + 1);
                }
            }
        }
        return result;
    }

    @Override
    public Optional<GameObject> getActualSelection() {
        return this.actualSelection.isPresent() ? Optional.of(this.actualSelection.get().getValue()) : Optional.empty();
    }

}

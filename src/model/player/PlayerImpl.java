package model.player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.Objective;
import model.objects.structures.ResourceProducer;
import model.objects.unit.Unit;
import model.races.Race;
import model.resources.Gold;
import model.resources.Population;
import model.resources.Resource;
import model.resources.Wood;

/**
 * The player for the current game.     FORNIRE DOC DI CLASSGRAPH
 */
public class PlayerImpl implements Player {

    private final String name;
    private final int id;
    private final Race race;
    private final List<ResourceProducer> producersOwned;
    private final Map<Resource, Integer> resources;
    private final Objective objective;
    private final SkillTree skillTree;
    private final List<Unit> units;

    /**
     * Initialize the player with its informations.
     * 
     * @param name          the name of the player
     * 
     * @param id            the unique identifier of the player
     * 
     * @param race          the race of the player
     * 
     * @param objective     the objective of the player
     * 
     * @param initialValues the initial values of each resource
     */
    public PlayerImpl(final String name, final int id, final Race race, final Objective objective,
            final int initialValues) {
        this.name = name;
        this.id = id;
        this.race = race;
        this.objective = objective;
        this.producersOwned = new LinkedList<>();
        // TODO Get the initial value from the current GameMode selected
        this.resources = this.getResource(initialValues);
        this.skillTree = new SkillTreeImpl(this);
        this.units = new ArrayList<>();
    }

    /**
     * @return the map initialized with every Resource implemented
     */
    private Map<Resource, Integer> getResource(final int value) {
        final Map<Resource, Integer> resourcesMap = new HashMap<>();
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.resources").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.resources.Resource");
            List<String> widgetClassNames = widgetClasses.getNames();

            widgetClassNames.forEach(i -> {
                try {
                    final Class<?> clazz = Class.forName(i);
                    final Object object = clazz.newInstance();
                    resourcesMap.put((Resource) object, value);
                } catch (ClassNotFoundException e) {
                    throw new IllegalAccessError();
                } catch (InstantiationException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            });
        }
        return resourcesMap;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public Race getRace() {
        return this.race;
    }

    @Override
    public int getResource(final Resource resource) {
        return this.resources.get(resource);
    }

    @Override
    public void addResource() {
        for (ResourceProducer rp : this.producersOwned) {
            this.resources.put(rp.getResource(), this.resources.get(rp.getResource()) + rp.getQuantity());
        }
    }

    @Override
    public void decreaseResource(final Resource resource, final int quantity) {
        if (this.resources.get(resource) - quantity < 0) {
            throw new IllegalArgumentException();
        } else {
            this.resources.put(resource, this.resources.get(resource) - quantity);
        }
    }

    @Override
    public Objective getObjective() {
        final Objective returnObjective = this.objective;
        return returnObjective;
    }

    @Override
    public void addUnit(final Unit unit) {
        this.units.add(unit);
    }

    @Override
    public void removeUnit(final Unit unit) {
        if (this.units.contains(unit)) {
            this.units.remove(unit);
        } else {
            throw new IllegalArgumentException("The selected Unit doesn't exist here");
        }
    }

    @Override
    public List<Unit> getUnits() {
        return Collections.unmodifiableList(this.units);
    }

    @Override
    public void resetUnits() {
        for (Unit unit : this.units) {
            unit.reset();
        }
    }

    /**
     * @return the description of the Player
     */
    public String toString() {
        String returnString = "Player " + this.id + "\nName: " + this.name + ", Race: " + this.race.getRaceName()
                + ", Resources:\n";
        for (Resource r : this.resources.keySet()) {
            returnString += "\t" + r.getName() + ": " + this.resources.get(r) + "\n";
        }
        returnString += "Units: " + this.units.size();
        return returnString;
    }

    /**
     * @param other the player to be compared
     * 
     * @return whether this player is the same of the one passed
     */
    public boolean equals(final Player other) {
        return this.id == other.getId();
    }

    @Override
    public SkillTree getSkillTree() {
        return this.skillTree;
    }

}

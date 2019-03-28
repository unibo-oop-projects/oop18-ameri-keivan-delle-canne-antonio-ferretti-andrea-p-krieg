package model.player;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.Objective;
import model.player.skilltree.SkillTree;
import model.player.skilltree.SkillTreeImpl;
import model.races.Race;
import model.resources.Resource;

/**
 * The player for the current game.     FORNIRE DOC DI CLASSGRAPH
 */
public class PlayerImpl implements Player {

    private final String name;
    private final int id;
    private final Race race;
    private final Map<Resource, Integer> resources;
    private final Objective objective;
    private final SkillTree skillTree;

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
        // TODO Get the initial value from the current GameMode selected
        this.resources = getResource(initialValues);
        this.skillTree = new SkillTreeImpl(this);
    }

    /**
     * @return the map initialized with every Resource implemented
     */
    private Map<Resource, Integer> getResource(final int value) {
        final Map<Resource, Integer> resourcesMap = new HashMap<>();
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.resources").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.resources.Resource").filter(c -> !c.getSimpleName().equals("AbstractResource"));
            final List<String> widgetClassNames = widgetClasses.getNames();

            widgetClassNames.forEach(i -> {
                try {
                    final Class<?> clazz = Class.forName(i);
                    final Object object = clazz.newInstance();
                    if (clazz.getSimpleName().equals("Population")) {
                        resourcesMap.put((Resource) object, 0);
                    } else {
                        resourcesMap.put((Resource) object, value);
                    }
                } catch (ClassNotFoundException e) {
                    throw new IllegalAccessError();
                } catch (InstantiationException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            });
        }
        return resourcesMap;
    }

    /**{@inheritDoc}**/@Override
    public String getName() {
        return this.name;
    }

    /**{@inheritDoc}**/@Override
    public int getId() {
        return this.id;
    }

    /**{@inheritDoc}**/@Override
    public Race getRace() {
        return this.race;
    }

    /**{@inheritDoc}**/@Override
    public int getResource(final Resource resource) {
        return this.resources.get(resource);
    }

    /**{@inheritDoc}**/@Override
    public void addResource(final Resource resource, final int quantity) {
        this.resources.put(resource, this.resources.get(resource) + quantity);
    }

    /**{@inheritDoc}**/@Override
    public void decreaseResource(final Resource resource, final int quantity) {
        if (this.resources.get(resource) - quantity < 0) {
            throw new IllegalArgumentException();
        } else {
            this.resources.put(resource, this.resources.get(resource) - quantity);
        }
    }

    /**{@inheritDoc}**/@Override
    public Objective getObjective() {
        final Objective returnObjective = this.objective;
        return returnObjective;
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

    /**{@inheritDoc}**/@Override
    public SkillTree getSkillTree() {
        return this.skillTree;
    }

    /**{@inheritDoc}**/@Override
    public Map<Resource, Integer> getResourceMap() {
        return Collections.unmodifiableMap(this.resources);
    }

}

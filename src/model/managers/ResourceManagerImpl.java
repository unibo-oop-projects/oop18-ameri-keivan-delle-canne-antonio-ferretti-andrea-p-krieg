package model.managers;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.player.Player;
import model.resources.Resource;

/**
 * The manager of the resources.
 */
public class ResourceManagerImpl implements ResourceManager {

    private final Map<Player, Map<Resource, Integer>> globalResources;

    /**
     * @param players       the players in game
     * 
     * @param initialValues the initial values of each resource
     */
    public ResourceManagerImpl(final List<Player> players, final int initialValues) {
        this.globalResources = new HashMap<>();
        players.forEach(p -> this.globalResources.put(p, this.getResource(initialValues)));
    }

    @Override
    public void increaseResource(final Player player, final Resource resource, final int quantity) {
        final Map<Resource, Integer> provisory = this.globalResources.get(player);
        provisory.put(resource, provisory.get(resource) + quantity);
    }

    @Override
    public void decreaseResource(final Player player, final Resource resource, final int quantity) {
        final Map<Resource, Integer> provisory = this.globalResources.get(player);
        if (provisory.get(resource) - quantity < 0) {
            throw new IllegalArgumentException();
        } else {
            provisory.put(resource, provisory.get(resource) - quantity);
        }
    }

    @Override
    public int getResource(final Player player, final Resource resource) {
        return this.globalResources.get(player).get(resource);
    }

    @Override
    public Map<Resource, Integer> getPlayerResourceMap(final Player player) {
        return Collections.unmodifiableMap(this.globalResources.get(player));
    }

    /**
     * @return the map initialized with every Resource implemented
     */
    private Map<Resource, Integer> getResource(final int value) {
        final Map<Resource, Integer> resourcesMap = new HashMap<>();
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.resources").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.resources.Resource")
                    .filter(c -> !c.getSimpleName().equals("AbstractResource"));
            List<String> widgetClassNames = widgetClasses.getNames();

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

    /**
     * @param player the player from which get the resource map
     * 
     * @return the string representation of the player's resources
     */
    public String toString(final Player player) {
        String returnString = "";
        final Map<Resource, Integer> provisory = this.globalResources.get(player);
        for (Resource r : provisory.keySet()) {
            returnString += "\t" + r.getName() + ": " + provisory.get(r) + "\n";
        }
        return returnString;
    }

}

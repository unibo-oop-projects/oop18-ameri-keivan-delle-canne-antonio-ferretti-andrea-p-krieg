package model.managers;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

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
    private final Map<Player, Map<Resource, Integer>> maxResources;

    /**
     * @param players       the players in game
     * 
     * @param initialValues the initial values for each resource
     * 
     * @param maxValues     the max values for each resource
     */
    public ResourceManagerImpl(final List<Player> players, final int initialValues, final int maxValues) {
        this.globalResources = new HashMap<>();
        this.maxResources = new HashMap<>();
        players.forEach(p -> this.globalResources.put(p, this.getResource(initialValues)));
        players.forEach(p -> this.maxResources.put(p, this.getResource(maxValues)));
    }

    /** @{inheritDoc} **/
    @Override
    public void increaseResource(final Player player, final Resource resource, final int quantity, final int modifier) {
        final Map<Resource, Integer> provisory = this.globalResources.get(player);
        if (provisory.get(resource) + quantity > this.maxResources.get(player).get(resource)) {
            provisory.put(resource, maxResources.get(player).get(resource));
        } else {
            provisory.put(resource, provisory.get(resource) + quantity);
        }
    }

    /** @{inheritDoc} **/
    @Override
    public void decreaseResource(final Player player, final Resource resource, final int quantity) {
        final Map<Resource, Integer> provisory = this.globalResources.get(player);
        if (provisory.get(resource) - quantity < 0) {
            throw new IllegalArgumentException();
        } else {
            provisory.put(resource, provisory.get(resource) - quantity);
        }
    }

    /** @{inheritDoc} **/
    @Override
    public int getResource(final Player player, final Resource resource) {
        return this.globalResources.get(player).get(resource);
    }

    /** @{inheritDoc} **/
    @Override
    public Map<Resource, Integer> getPlayerResourceMap(final Player player) {
        return Collections.unmodifiableMap(this.globalResources.get(player));
    }

    /** @{inheritDoc} **/
    @Override
    public Map<Resource, Integer> getPlayerMaxResourceMap(final Player player) {
        return Collections.unmodifiableMap(this.maxResources.get(player));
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

    /** @{inheritDoc} **/
    @Override
    public String toString(final Player player) {
        String returnString = "";
        final Map<Resource, Integer> provisory = this.globalResources.get(player);
        final Map<Resource, Integer> prov = this.maxResources.get(player);
        for (Resource r : provisory.keySet()) {
            returnString += r.getName() + ": " + provisory.get(r) + " / " + prov.get(r) + "\n";
        }
        return returnString;
    }

    /** @{inheritDoc} **/
    @Override
    public void setMax(final Player player, final int quantity) {
        for (Entry<Resource, Integer> e : this.maxResources.get(player).entrySet()) {
            if (e.getKey().getModifier().isPresent()) {
                e.setValue(quantity / e.getKey().getModifier().get());
            } else {
                e.setValue(quantity);
            }
            if (this.globalResources.get(player).get(e.getKey()) > this.maxResources.get(player).get(e.getKey())) {
                this.globalResources.get(player).put(e.getKey(), this.maxResources.get(player).get(e.getKey()));
            }
        }
    }

}

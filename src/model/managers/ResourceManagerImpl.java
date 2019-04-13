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
import model.resources.BasicResources;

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
    public void increaseResource(final Player player, final Resource resource, final int quantity, final double modifier) {
        final Map<Resource, Integer> provisory = this.globalResources.get(player);
        if (provisory.get(resource) + quantity * modifier > this.maxResources.get(player).get(resource)) {
            provisory.put(resource, maxResources.get(player).get(resource));
        } else {
            provisory.put(resource, provisory.get(resource) + quantity * (int) modifier);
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
        for (Resource r : BasicResources.values()) {
            if (r.getName().equals("Population")) {
                resourcesMap.put(r, 0);
            } else {
                resourcesMap.put(r, value);
            }
        }
        return resourcesMap;
    }

    /** @{inheritDoc} **/
    @Override
    public String getPlayerResourcesInfo(final Player player) {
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
    public void increaseMax(final Player player, final int quantity) {
        for (Entry<Resource, Integer> e : this.maxResources.get(player).entrySet()) {
            e.setValue(e.getValue() + quantity * e.getKey().getModifier().orElse(1));
            if (this.globalResources.get(player).get(e.getKey()) > this.maxResources.get(player).get(e.getKey())
                    && !e.getKey().getName().equals("Population")) {
                this.globalResources.get(player).put(e.getKey(), this.maxResources.get(player).get(e.getKey()));
            }
        }
    }

    /** @{inheritDoc} **/
    @Override
    public void resetMax(final Player player) {
        this.maxResources.get(player).entrySet().forEach(e -> e.setValue(0));
    }
}

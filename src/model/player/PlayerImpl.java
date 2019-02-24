package model.player;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import model.Objective;
import model.objects.ResourceProducer;
import model.objects.races.Race;
import model.resources.Gold;
import model.resources.Population;
import model.resources.Resource;
import model.resources.Wood;
/**
 * The player for the current game.
 */
public class PlayerImpl implements Player {

    private final String name;
    private final int id;
    private final Race race;
    private final List<ResourceProducer> producersOwned;
    private final Map<Resource, Integer> resources;
    private final Objective objective;
    private final SkillTree skillTree;

    /**
     * Initialize the player with its informations.
     * 
     * @param name the name of the player
     * 
     * @param id the unique identifier of the player
     * 
     * @param tribe the tribe of the player
     * 
     * @param objective the objective of the player
     */
    public PlayerImpl(final String name, final int id, final Race tribe, final Objective objective) {
        this.name = name;
        this.id = id;
        this.race = tribe;
        this.objective = objective;
        this.producersOwned = new LinkedList<>();
        this.resources = new HashMap<>();
        // TODO Get the initial value from the current GameMode selected
        this.resources.put(new Gold(), 0);
        this.resources.put(new Wood(), 0);
        this.resources.put(new Population(), 0);
        this.skillTree = new SkillTreeImpl();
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

}

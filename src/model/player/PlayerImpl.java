package model.player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import model.Objective;
import model.objects.structures.ResourceProducer;
import model.objects.unit.Unit;
import model.races.Race;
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
    private final List<Unit> units;

    /**
     * Initialize the player with its informations.
     * 
     * @param name      the name of the player
     * 
     * @param id        the unique identifier of the player
     * 
     * @param race      the race of the player
     * 
     * @param objective the objective of the player
     */
    public PlayerImpl(final String name, final int id, final Race race, final Objective objective) {
        this.name = name;
        this.id = id;
        this.race = race;
        this.objective = objective;
        this.producersOwned = new LinkedList<>();
        this.resources = new HashMap<>();
        // TODO Get the initial value from the current GameMode selected
        this.resources.put(new Gold(), 0);
        this.resources.put(new Wood(), 0);
        this.resources.put(new Population(), 0);
        this.skillTree = new SkillTreeImpl();
        this.units = new ArrayList<>();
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

}

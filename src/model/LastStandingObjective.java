package model;

import java.util.Map;

import model.map.Case;
import model.player.Player;
import util.Coordinates;

/**
 * This is the standard Objective that is winning if the player is the last one alive.
 */
public class LastStandingObjective implements Objective {

    private final String description = "Remain the only one";
    
    @Override
    public String getDescription() {
        return this.description;
    }

    @Override
    public boolean isCompleted(final Map<Coordinates, Case> actualGameMap, final Player player) {
        return actualGameMap.entrySet().stream().anyMatch(x -> x.getValue().getOwner().isPresent() && !x.getValue().getOwner().get().equals(player));
    }

}

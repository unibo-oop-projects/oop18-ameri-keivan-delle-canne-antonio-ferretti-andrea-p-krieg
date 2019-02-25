package model;

import java.util.Optional;

import model.map.GameMap;
import model.objects.unit.Unit;
import model.player.Player;
import util.CoordinatesImpl;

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
    public boolean isCompleted(final GameMap actualGameMap, final Player player) {
        // TODO check with getUnit and 2 for cicles the map
        for (int i = 0; i < actualGameMap.getMapSize(); i++) {
            for (int j = 0; j < actualGameMap.getMapSize(); j++) {
                final Optional<Unit> unit = actualGameMap.getUnit(new CoordinatesImpl(i, j));
                if (unit.isPresent()) {
                    if (unit.get().getOwner().isPresent() && !unit.get().getOwner().get().equals(player)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

}

package model;

import java.util.Optional;

import model.map.ModifiableGameMap;
import model.objects.structures.OwnableStructure;
import model.objects.structures.Structure;
import model.objects.unit.Unit;
import model.player.Player;
import util.Coordinates;

/**
 * This is the standard Objective that is winning if the player is the last one
 * alive.
 */
public class LastStandingObjective implements Objective {

    private static final String DESCRIPTION = "Remain the only one";

    private final String description = DESCRIPTION;

    /**{@inheritDoc}**/@Override
    public String getDescription() {
        return this.description;
    }

    /**{@inheritDoc}**/@Override
    public boolean isCompleted(final ModifiableGameMap actualGameMap, final Player player) {
        for (int i = 0; i < actualGameMap.getMapSize().getKey(); i++) {
            for (int j = 0; j < actualGameMap.getMapSize().getValue(); j++) {
                final Optional<Unit> unit = actualGameMap.getUnit(new Coordinates(i, j));
                final Optional<Structure> structure = actualGameMap.getStructure(new Coordinates(i, j));
                if (unit.isPresent()) {
                    if (unit.get().getOwner().isPresent() && !unit.get().getOwner().get().equals(player)) {
                        return false;
                    }
                }
                if (structure.isPresent()) {
                    if (structure.get().getOwner().isPresent() && !structure.get().getOwner().get().equals(player)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

}

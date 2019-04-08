package model;

import java.util.Optional;

import model.map.ModifiableGameMap;
import model.objects.structures.City;
import model.objects.structures.OwnableStructure;
import model.player.Player;
import util.Coordinates;

/**
 * The objective of conquering and holding 5 cities simultaneously.
 */
public class CitiesOwnedObjective implements Objective {

    private static final String DESCRIPTION = "Own 5 cities";

    private final String description = DESCRIPTION;

    /** {@inheritDoc} **/
    @Override
    public String getDescription() {
        return this.description;
    }

    /** {@inheritDoc} **/
    @Override
    public boolean isCompleted(final ModifiableGameMap actualGameMap, final Player player) {
        int cities = 0;
        for (int i = 0; i < actualGameMap.getMapSize(); i++) {
            for (int j = 0; j < actualGameMap.getMapSize(); j++) {
                final Optional<OwnableStructure> structure = actualGameMap.getStructure(new Coordinates(i, j));
                if (structure.isPresent()) {
                    if (structure.get() instanceof City && structure.get().getOwner().isPresent()) {
                        cities++;
                    }
                }
            }
        }
        return cities > 4 ? true : false;
    }

}

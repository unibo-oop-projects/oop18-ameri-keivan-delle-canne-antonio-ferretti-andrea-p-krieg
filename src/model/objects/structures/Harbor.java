package model.objects.structures;

import java.util.List;

import com.google.common.base.Function;

import model.managers.SkillTreeManager;
import model.objects.AbstractGameObject;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Vehicle;
import model.player.Player;
import model.player.skilltree.ShipLevel;
import model.player.skilltree.SkillTreeAttribute;

/**
 * The VehicleProducer that produces ships.
 */
public class Harbor extends AbstractGameObject implements VehicleProducer {

    private static final String TERRAIN = "Water";
    private final SkillTreeManager skillTreeManager;
//    Function<Player, Vehicle> getVehicleForPlayer;

    public Harbor(SkillTreeManager skillTreeManager) {// Function<Player, Vehicle> getVehicleForPlayer
        this.skillTreeManager = skillTreeManager;
    }

    /** {@inheritDoc} **/
    @Override
    public Vehicle getVehicle(final Unit unit) {
//        return getVehicleForPlayer.apply(unit.getOwner());
        final List<SkillTreeAttribute> attributes = this.skillTreeManager.getAllPlayerAttributes(unit.getOwner().get());
        if (attributes.stream().filter(a -> a instanceof ShipLevel).findFirst().isPresent()) {
            return ((ShipLevel) (attributes.stream().filter(a -> a instanceof ShipLevel).findFirst().get()))
                    .getActualShip(unit);
        } else {
            throw new IllegalStateException();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return terrain.getId().equals(TERRAIN);
    }

    /** {@inheritDoc} **/
    @Override
    public String getDescription() {
        return "Harbor\n" + super.getOwnerName();
    }
}

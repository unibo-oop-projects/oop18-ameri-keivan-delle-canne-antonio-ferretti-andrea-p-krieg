package model.map;

import java.util.Optional;

import model.objects.AbstractGameObject;
import model.objects.structures.ResourceProducer;
import model.objects.structures.Structure;
import model.objects.structures.VehicleProducer;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;

/**
 * TODO implement actions on city.
 *
 */
public class CaseImpl extends AbstractGameObject implements Case {

    private final Terrain terrain;
    private Optional<Unit> unit = Optional.empty();
    private Optional<Structure> structure = Optional.empty();

    public CaseImpl(Terrain terrain) {
        this.terrain = terrain;
    }

    @Override
    public Optional<Unit> getUnit() {
        return this.unit;
    }

    @Override
    public boolean canStep(final Unit pg) {
        return !this.unit.isPresent() ? true : false;
    }

    @Override
    public Terrain getTerrain() {
        return this.terrain;
    }

    @Override
    public void setStructure(final Structure structure) {
        if (this.structure.isPresent()) {
            throw new IllegalStateException("Structure " + structure.getDescription() + " already present");
        }
        if (!structure.canBeBuilt(this.terrain)) {
            throw new IllegalArgumentException("Can't build " + structure.getDescription() + " in " + terrain.getDescription());
        }
        this.structure = Optional.of(structure);
    }

    @Override
    public Optional<Structure> getStructure() {
        return this.structure;
    }

    @Override
    public void removeStructure() {
        this.structure = Optional.empty();
    }

    // stuff to do when a unit is set on the case
    private void onStep(final Unit unit) {
        if (!this.unit.isPresent()) {
            throw new IllegalStateException();
        }
        if (!this.unit.get().equals(unit)) {
            throw new IllegalArgumentException();
        }
        if (this.structure.isPresent()) {
            if (this.structure.get() instanceof ResourceProducer && !this.structure.get().getOwner().isPresent()) {
                this.structure.get().setOwner(unit.getOwner().get());
            }
            //TODO if(this.structure.get() instanceof City)
            if (this.structure.get() instanceof VehicleProducer) {
                //this.unit = Optional.of(((VehicleProducer) this.structure.get()).getVehicle(unit));
            }
        }
    }

    @Override
    public void setUnit(final Unit unit) {
        if (this.unit.isPresent()) {
            throw new IllegalStateException();
        }
        if (!canStep(unit)) {
            throw new IllegalArgumentException();
        }
        this.unit = Optional.of(unit);
        onStep(unit);
    }

    @Override
    public void removeUnit() {
        this.unit = Optional.empty();
    }

    @Override
    public String getDescription() {
        return "BOH";
    }

}

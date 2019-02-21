package model;

import java.security.acl.Owner;
import java.util.Optional;

import model.objects.AbstractGameObject;
import model.objects.Pg;
import model.objects.ResourceProducer;
import model.objects.Structure;
import model.objects.Terrain;
import model.objects.Vehicle;
import model.objects.VehicleProducer;

public class CaseImpl extends AbstractGameObject implements Case {

    private final Terrain terrain;
    private Optional<Pg> pg = Optional.empty();
    private Optional<Structure> structure = Optional.empty();

    public CaseImpl(Terrain terrain) {
        this.terrain = terrain;
    }

    @Override
    public Optional<Pg> getPg() {
        return this.pg;
    }

    @Override
    public boolean canStep(final Pg pg) {
        return !this.pg.isPresent() && pg.getAbilities().containsAll(this.terrain.getRequiredAbilities()) ? true
                : false;
    }

    @Override
    public Terrain getTerrain() {
        return this.terrain;
    }

    @Override
    public void setStructure(final Structure structure) {
        if (this.structure.isPresent()) {
            throw new IllegalStateException();
        }
        if (!structure.canBeBuilt(this.terrain)) {
            throw new IllegalArgumentException();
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

    //stuff to do when a pg is set on the case
   private void onStep(final Pg pg) {
        if (!this.pg.isPresent()) {
            throw new IllegalStateException();
        }
        if (!this.pg.get().equals(pg)) {
            throw new IllegalArgumentException();
        }
        if (this.structure.isPresent()) {
            if (this.structure.get() instanceof ResourceProducer && !this.structure.get().getOwner().isPresent()) {
                this.structure.get().setOwner(pg.getOwner().get());
            }
            if (this.structure.get() instanceof VehicleProducer) {
                this.pg = Optional.of(((VehicleProducer) this.structure.get()).getVeicle(pg));
            }
        }
    }

    @Override
    public void setPg(final Pg pg) {
        if (this.pg.isPresent()) {
            throw new IllegalStateException();
        }
        if (!canStep(pg)) {
            throw new IllegalArgumentException();
        }
        this.pg = Optional.of(pg);
        onStep(pg);
    }

    @Override
    public void removePg() {
        this.pg = Optional.empty();
    }

}

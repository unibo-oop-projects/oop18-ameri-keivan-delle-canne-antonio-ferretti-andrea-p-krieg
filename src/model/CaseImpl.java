package model;

import java.security.acl.Owner;
import java.util.Optional;
import model.objects.AbstractGameObject;
import model.objects.Structure;
import model.objects.Terrain;
import model.objects.unit.Unit;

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
        return !this.unit.isPresent()  ? true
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

    @Override
    public void onStep(final Unit unit) {
        if (this.structure.isPresent() && !this.structure.get().getOwner().isPresent()) {
        	this.structure.get().setOwner(unit.getOwner().get());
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
    }

    @Override
    public void removeUnit() {
        this.unit = Optional.empty();
    }

}

package model.objects;

import java.util.Optional;

public class BasicTerrain extends AbstractTerrain {

    public BasicTerrain() {
    }

    @Override
    public void removeStructure() {
        // TODO Auto-generated method stub

    }

    @Override
    public void buildStructure() {
        // TODO Auto-generated method stub

    }

    @Override
    public Optional<Structure> getAssociatedStructure() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean isStructureOnTerrain() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void capture(Pg pg) {
        // TODO Auto-generated method stub

    }

    @Override
    public boolean canStep(Pg pg) {
        // TODO Auto-generated method stub
        return false;
    }
}

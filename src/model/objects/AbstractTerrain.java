package model.objects;

import java.util.Optional;

import model.objects.GameObject.Id;

public class AbstractTerrain extends AbstractGameObject implements Terrain {
    @Override
    public Id getId() {
        return new Id("Terrain," + super.getId().get());
    }

    @Override
    public Optional<Integer> getResourceQuantity() {
        // TODO Auto-generated method stub
        return null;
    }
}

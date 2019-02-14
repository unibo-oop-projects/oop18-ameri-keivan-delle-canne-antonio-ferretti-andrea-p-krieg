package model.objects;

import model.objects.GameObject.Id;

public class AbstractTerrain extends AbstractGameObject implements Terrain {
    @Override
    public Id getId() {
        return new Id("Terrain," + super.getId().get());
    }
}

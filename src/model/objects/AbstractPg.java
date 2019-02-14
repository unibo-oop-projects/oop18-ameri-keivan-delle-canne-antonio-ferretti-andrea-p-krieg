package model.objects;

public abstract class AbstractPg extends AbstractGameObject implements Pg {
    @Override
    public Id getId() {
        return new Id("Pg," + super.getId().get());
    }
}

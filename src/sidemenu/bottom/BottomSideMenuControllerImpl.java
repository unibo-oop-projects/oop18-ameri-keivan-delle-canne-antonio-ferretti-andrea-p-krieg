package sidemenu.bottom;

import java.util.List;
import java.util.Optional;

import controller.SecondaryControllerImpl;
import model.ModelController;
import model.objects.GameObject;
import model.objects.unit.Unit;
import view.UpdatableView;

/**
 * AMERI.
 */
public class BottomSideMenuControllerImpl extends SecondaryControllerImpl implements BottomSideMenuController {

    private final ModelController model;

    /**
     * a.
     * 
     * @param view  .
     * @param model .
     */
    public BottomSideMenuControllerImpl(final UpdatableView view, final ModelController model) {
        super(view);
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void createUnit(final int unitLevel) {
        model.createUnitFromSelectedCity(unitLevel);
        super.notifyObserver();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<GameObject> getActualSelection() {
        return model.getActualSelection();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean canCreate() {
        return model.canCreate();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean hasEnoughResourcesToCreate(final Unit unit) {
        if (!unit.getOwner().isPresent()) {
            throw new IllegalStateException();
        } else {
            if (unit.getUnitCost().isPresent()) {
                return model.hasEnoughResources(unit.getUnitCost().get());
            }
            return true;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Unit> getPossibleUnit() {
        return model.getPossibleUnit();
    }

}

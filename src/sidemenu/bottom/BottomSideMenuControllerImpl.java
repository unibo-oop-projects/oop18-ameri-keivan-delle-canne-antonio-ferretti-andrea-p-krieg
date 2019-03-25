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

    @Override
    public void createUnit(final int unitLevel) {
        model.createUnitFromSelectedCity(unitLevel);
        super.notifyObserver();
    }

    @Override
    public Optional<GameObject> getActualSelection() {
        return model.getActualSelection();
    }

    @Override
    public boolean canCreate() {
        return (getActualSelection().isPresent() && getActualSelection().get().getOwner().isPresent())
                ? (getActualSelection().get().hasComplexDescription()
                        && model.getCurrentPlayer().equals(getActualSelection().get().getOwner().get())) // SISTEMA
                : false;
    }

    @Override
    public List<Unit> getPossibleUnit() {
        if(!getActualSelection().isPresent() || !getActualSelection().get().getOwner().isPresent()) {
            throw new IllegalStateException();
        }
        return getActualSelection().get().getOwner().get().getSkillTree().getPossibleUnit();
    }
}

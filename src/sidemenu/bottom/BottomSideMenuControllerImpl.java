package sidemenu.bottom;

import java.util.List;
import java.util.Optional;

import controller.MainController;
import controller.SecondaryControllerImpl;
import controller.Updater;
import model.ModelController;
import model.objects.GameObject;
import model.objects.unit.Unit;
import view.UpdatableView;
import view.ViewController;

/**
 * AMERI.
 */
public class BottomSideMenuControllerImpl extends SecondaryControllerImpl implements BottomSideMenuController {

    private final ModelController model;
    private MainController observer;

    /**
     * a.
     * @param view .
     * @param model .
     */
    public BottomSideMenuControllerImpl(final UpdatableView view, final ModelController model) {
        super(view);
        this.model = model;
    }

    @Override
    public void createUnit(final int unitLevel) {
        model.createUnitFromSelectedCity(unitLevel);
    }

    @Override
    public void addObserver(final MainController observer) {
        this.observer = observer;
    }

    @Override
    public void notifyObserver() {
        this.observer.update();
    }

    @Override
    public Optional<GameObject> getActualSelection() {
        return model.getActualSelection();
    }
}

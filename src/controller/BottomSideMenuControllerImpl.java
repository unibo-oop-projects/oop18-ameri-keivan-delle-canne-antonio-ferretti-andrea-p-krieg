package controller;

import java.util.List;
import java.util.Optional;

import model.objects.GameObject;
import model.objects.unit.Unit;
import newmodel.GameCommandsUsingSelection;
import view.UpdatableView;

/**
 * AMERI.
 */
public class BottomSideMenuControllerImpl extends SecondaryControllerImpl implements BottomSideMenuController {

    private final GameCommandsUsingSelection model;

    /**
     * a.
     * 
     * @param view  .
     * @param model .
     */
    public BottomSideMenuControllerImpl(final UpdatableView view, final GameCommandsUsingSelection model) {
        super(view);
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void createUnit(final int unitLevel) {
        model.createUnitFromSelectedCity(model.getPossibleUnit().get(unitLevel));
        super.notifyObserver();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<GameObject> getActualSelection() {//TODO non può ritornare GameObject
        return Optional.empty();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean canCreate() {//TODO add the unit
        return true;
//        return model.canCreateUnit(unit);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean hasEnoughResourcesToCreate(final Unit unit) { //TODO da togliere e unire a metodo sopra, in sao diventa privato
        if (!unit.getOwner().isPresent()) {
            throw new IllegalStateException();
        } else {
//            return model.hasEnoughResources(unit);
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

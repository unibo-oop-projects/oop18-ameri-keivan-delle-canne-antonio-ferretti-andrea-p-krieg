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
public class BottomSideMenuControllerImpl extends AbstractSecondaryController implements BottomSideMenuController {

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
	public String getActualSelectionName() {
		if (!model.getActualSelection().isPresent()) {
			return "Nothing selected";
		} else {
			return model.getActualSelection().get().getValue().getDescription();
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int getNumberOfPossibleUnit() {
		return model.getPossibleUnit().size();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String getUnitName(final int level) {
		return getUnit(level).getName();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String getUnitCostToString(final int level) {
		return getUnit(level).getCostToString();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean canCreate() {
		return model.canSelectedCityCreate();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean hasEnoughResourcesToCreate(final int level) {
		return model.canCreateUnit(getUnit(level));
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<Unit> getPossibleUnit() {
		return model.getPossibleUnit();
	}
	
	private Unit getUnit(final int level) {	//TODO: OK DENTRO IL CONTROLLER? se si mettere nella doc dei metodi
											//      che lo chiamo che posso langiare l'eccezione.
		if(getNumberOfPossibleUnit() > level) {
			return getPossibleUnit().get(level);
		} else {
			throw new IllegalStateException();
		}
	}
	
}

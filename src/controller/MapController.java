package controller;

import static controller.ModelToViewConverterUtils.modelObjectToViewId;
import static controller.ModelToViewConverterUtils.modelSelectionToViewId;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import model.objects.structures.Structure;
import model.objects.unit.Unit;
import newmodel.GameCommandsUsingSelection;
import controller.selection.Selection;
import util.Coordinates;
import view.UpdatableView;
import view.map.VariableCasePart;
import view.map.CaseBuilder;
import view.map.VariableCasePartBuilder;

/**
 * The controller of the map.
 * TODO controller che usano selction dovranno avere un selection controller(questo controller)
 */
public class MapController extends SecondaryControllerImpl {

    private final GameCommandsUsingSelection model;

    /**
     * @param view  the view related to this controller
     * 
     * @param model the model of the game
     */
    public MapController(final UpdatableView view, final GameCommandsUsingSelection model) {
        super(view);
        this.model = model;
    }

    /**
     * this method needs to be called only the first draw since the terrains of the map don't vary.
     * @return the terrains of the map based on the actual state of the model
     */
    public Map<Coordinates, String> getTerrains() {
        Map<Coordinates, String> mapBase = new HashMap<>();
        for (int i = 0; i < this.model.getMapSize().getKey(); i++) {
            for (int j = 0; j < this.model.getMapSize().getValue(); j++) {
                Coordinates cords = new Coordinates(i, j);
                mapBase.put(cords, modelObjectToViewId(this.model.getTerrain(cords)));
            }
        }
        return mapBase;
    }

    /**
     * this method is called at each refresh of the view.
     * @return a grid representing the actual state of the map
     */
    public Map<Coordinates, VariableCasePart> getActualMapState() {
        //TODO do this with the GameMapBuilder
        Map<Coordinates, VariableCasePart> grid = new HashMap<>();
        for (int i = 0; i < this.model.getMapSize().getKey(); i++) {
            for (int j = 0; j < this.model.getMapSize().getValue(); j++) {
                Coordinates cords = new Coordinates(i, j);
                grid.put(cords, getCase(cords));
            }
        }
        return grid;
    }

    // gets the case
    //TODO do this in map builder, as the view
    private VariableCasePart getCase(final Coordinates cords) {
        final Optional<Unit> unit = this.model.getUnit(cords);
        final Optional<Structure> structure = this.model.getStructure(cords);
        final Optional<Selection> selection = this.model.getCaseSelection(cords);
        final CaseBuilder<VariableCasePart> builder = new VariableCasePartBuilder();
        if (structure.isPresent()) {
            builder.setBottom(modelObjectToViewId(structure.get()));
        }
        if (unit.isPresent()) {
            builder.setTop(modelObjectToViewId(unit.get()));
        }
        if (selection.isPresent()) {
            builder.setBorder(modelSelectionToViewId(selection.get()));
        }
        return builder.build();
    }

    /**
     * Handle the hit on a cell done by the User.
     * 
     * @param cords The cords in which the user hit
     */
    public void cellHit(final Coordinates cords) {
        this.model.selectPosition(cords);
        super.notifyObserver();
    }

}

package controller;

import java.util.Optional;

import controller.selection.BasicUnitActionSelection;
import controller.selection.GameObjectSelection;
import controller.selection.Selection;
import controller.selection.SelectionController;
import javafx.util.Pair;
import model.objects.GameObject;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import newmodel.GameCommands;
import util.Coordinates;

/**
 * an implementation for the SelectionController interface. {@inheritDoc}
 */
public class SelectionControllerImpl implements SelectionController {

    private Optional<Pair<Coordinates, GameObject>> actualSelection = Optional.empty();
    private final GameCommands model;

    /**
     * 
     * @param model where the selection acts
     */
    public SelectionControllerImpl(final GameCommands model) {
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void selectPosition(final Coordinates cords) {
        Optional<Selection> newSelection = getCaseSelection(cords); // the one that also appears in the
        if (!newSelection.isPresent()) {
            selectNext(cords);
        } else {
            Selection selection = newSelection.get();
            if (selection instanceof GameObjectSelection) {
                selectNext(cords);
            } else if (selection instanceof BasicUnitActionSelection) {
                BasicUnitActionSelection action = (BasicUnitActionSelection) selection;
                switch (action) {
                case MOVEMENT:
                    this.model.moveUnit(this.actualSelection.get().getKey(), cords);
                    updateUnitSelection(cords, (Unit) this.actualSelection.get().getValue());
                    break;
                case ATTACK:
                    Optional<Coordinates> battleResult = this.model.makeUnitFight(this.actualSelection.get().getKey(),
                            cords);
                    if (!battleResult.isPresent()) {
                        this.actualSelection = Optional.empty();
                    } else {
                        updateUnitSelection(battleResult.get(), (Unit) this.actualSelection.get().getValue());
                    }
                    break;
                default:
                    throw new IllegalStateException();
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    // selects the object under the actually selected one, if the actual one is a
    // terrain(the bottom layer), actual selection is set to empty
    private void selectNext(final Coordinates cords) {
        Optional<Unit> newUnit = this.model.getUnit(cords);
        Optional<Structure> newStruct = this.model.getStructure(cords);
        Terrain newTerrain = this.model.getTerrain(cords);
        if (!this.actualSelection.isPresent() || !this.actualSelection.get().getKey().equals(cords)) {
            setActualSelection(cords,
                    newUnit.isPresent() ? newUnit.get() : (newStruct.isPresent() ? newStruct.get() : newTerrain));
        } else {
            GameObject actualGo = this.actualSelection.get().getValue();
            if (actualGo instanceof Terrain) {
                this.actualSelection = Optional.empty();
            } else if (actualGo instanceof Structure) {
                setActualSelection(cords, this.model.getTerrain(cords));
            } else if (actualGo instanceof Unit) {
//                if (actualGo instanceof Vehicle) { //enables the unit on the vehicle to be selected
//                    setActualSelection(cords, ((Vehicle) actualGo).getPassenger());
//                } else {
                setActualSelection(cords,
                        this.model.getStructure(cords).isPresent() ? this.model.getStructure(cords).get()
                                : this.model.getTerrain(cords));
//                }
            }
        }
    }

    // updates the selction of the unit after performing an action with it, if can
    // move update cords, else reset
    private void updateUnitSelection(final Coordinates cords, final Unit unit) {
        if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Unit)) {
            throw new IllegalStateException();
        }
        if (this.model.getValidUnitMovements(cords).isEmpty() && this.model.getValidUnitAttacks(cords).isEmpty()) {
            this.actualSelection = Optional.empty();
        } else {
            setActualSelection(cords, this.model.getUnit(cords).get());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Selection> getCaseSelection(final Coordinates cords) {
        if (!this.getActualSelection().isPresent()) {
            return Optional.empty();
        } else {
            final Pair<Coordinates, GameObject> selection = this.actualSelection.get();
            if (selection.getKey().equals(cords)) {
                return Optional.of(getGameObjectType(selection.getValue()));
            } else if (getGameObjectType(selection.getValue()).equals(GameObjectSelection.UNIT)) {
                if (this.model.getValidUnitAttacks(selection.getKey()).contains(cords)) {
                    return Optional.of(BasicUnitActionSelection.ATTACK);
                } else if (this.model.getValidUnitMovements(selection.getKey()).contains(cords)) {
                    return Optional.of(BasicUnitActionSelection.MOVEMENT);
                }
            }
        }
        return Optional.empty();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Pair<Coordinates, GameObject>> getActualSelection() {
        return this.actualSelection;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void select(final Coordinates cords, final GameObjectSelection selection) {
        if (!isValidSelection(cords, selection)) {
            throw new IllegalArgumentException();
        }
        switch (selection) {
        case UNIT:
            setActualSelection(cords, this.model.getUnit(cords).get());
            break;
        case STRUCTURE:
            setActualSelection(cords, this.model.getStructure(cords).get());
            break;
        case TERRAIN:
            setActualSelection(cords, this.model.getTerrain(cords));
            break;

        default:
            throw new IllegalStateException();
        }
    }

    private void setActualSelection(final Coordinates cords, final GameObject gameObject) {
        this.actualSelection = Optional.of(new Pair<>(cords, gameObject));
    }

    private GameObjectSelection getGameObjectType(final GameObject gameObject) {
        if (gameObject instanceof Unit) {
            return GameObjectSelection.UNIT;
        } else if (gameObject instanceof Structure) {
            return GameObjectSelection.STRUCTURE;
        } else if (gameObject instanceof Terrain) {
            return GameObjectSelection.TERRAIN;
        } else {
            throw new IllegalArgumentException();
        }
    }

    private boolean isValidSelection(final Coordinates cords, final GameObjectSelection selection) {
        switch (selection) {
        case UNIT:
            if (this.model.getUnit(cords).isPresent()) {
                return true;
            }
            break;
        case STRUCTURE:
            if (this.model.getStructure(cords).isPresent()) {
                return true;
            }
            break;
        case TERRAIN:
            return true;
        default:
            return false;
        }
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resetSelection() {
        this.actualSelection = Optional.empty();
    }

}

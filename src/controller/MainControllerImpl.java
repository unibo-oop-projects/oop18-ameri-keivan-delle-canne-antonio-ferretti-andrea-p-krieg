package controller;

import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.GameRules;
import model.ModelController;
import model.objects.GameObject;
import model.player.Player;
import util.Coordinates;
import util.CoordinatesImpl;
import view.Case;
import view.CaseBuilder;
import view.CaseBuilderImpl;
import view.Selection;
import view.ViewController;

import static controller.ModelToViewConverter.modelObjectToViewId;
import static controller.ModelToViewConverter.modelSelectionToViewId;

/**
 * the controller class for the game MVC.
 */
public class MainControllerImpl implements MainController {

    private final view.ViewController view;
    private final ModelController model;

    /**
     * @param view The view to be attached
     * @param model The model to be attached
     */
    public MainControllerImpl(final ViewController view, final ModelController model) {
        this.model = model;
        this.view = view;
        this.view.setMainControler(this);
    }

    @Override
    public void startGame() {
        model.startGame();
        updateInGameView();
    }

    @Override
    public void setRules(final GameRules gameRules) {
        model.setRules(gameRules);
    }

    @Override
    public void setPlayers(final List<Player> gamePlayers) {
        model.setPlayers(gamePlayers);
    }

    private void updateInGameView() {
        // add the side panel drawing
        Map<Coordinates, Case> grid = generateMapViewFromModel();
        this.view.selectGameMap(grid);
        this.view.draw();
    }

    // TODO minimize creation of objects if possible(pattern flyweight), create
    // cases from factory and set equal method, same technique as images, same thing for coordinates, create a coordinates factory with cash
    private Map<Coordinates, Case> generateMapViewFromModel() {
        Map<Coordinates, Case> grid = new HashMap<>();
        int mapSize = this.model.getMapSize();
        for (int i = 0; i < mapSize; i++) {
            for (int j = 0; j < mapSize; j++) {
                Coordinates cords = new CoordinatesImpl(i, j);
                grid.put(cords, getCase(cords));
            }
        }
        return grid;
    }

    //don't use this, use a factory
    private Case getCase(final Coordinates cords) {
        Optional<GameObject> pg = this.model.getPg(cords);
        GameObject terrain = this.model.getTerrain(cords);
        Optional<Selection> selection = this.model.getSelection(cords);
        CaseBuilder builder = new CaseBuilderImpl(modelObjectToViewId(terrain));
        if (pg.isPresent()) {
            builder.setTopLayer(modelObjectToViewId(pg.get()));
        }
        if (selection.isPresent()) {
            builder.setBorder(modelSelectionToViewId(selection.get()));
        }
        return builder.build();
    }

    @Override
    public void cellHit(final Coordinates cords) {
        model.selectCell(cords);
        updateInGameView();
    }

}

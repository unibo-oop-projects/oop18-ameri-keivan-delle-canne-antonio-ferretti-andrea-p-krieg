//
//import java.util.HashMap;
//
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//import model.GameRules;
//import model.ModelController;
//import model.objects.unit.Unit;
//import model.objects.structures.Structure;
//import model.player.Player;
//import model.selection.Selection;
//import util.Coordinates;
//import util.CoordinatesImpl;
//import view.ViewController;
//import view.map.VariableCasePart;
//import view.map.VariableCasePartBuilder;
//import view.map.VariableCasePartBuilderImpl;
//
//import static controller.ModelToViewConverterUtils.modelObjectToViewId;
//import static controller.ModelToViewConverterUtils.modelSelectionToViewId;
//
///**
// * the controller class for the game MVC.
// */
//public class MainControllerImpl implements MainController {
//
//    private final ViewController view;
//    private final ModelController model;
////    private TopSideController topSideMenu;
//
//    /**
//     * @param view  The view to be attached
//     * @param model The model to be attached
//     */
//    public MainControllerImpl(final ViewController view, final ModelController model) {
//        this.model = model;
//        this.view = view;
//        this.view.setMainControler(this);
//        this.createSideMenu();
//    }
//
//    /**
//     * Initialize the top side menu.
//     */
//    private void createSideMenu() {
////        this.topSideMenu = new TopSideControllerImpl(this.model, new TopSide());
////        this.topSideMenu.addObserver(this);
//    }
//
//    @Override
//    public void startGame() {
//        drawInitialGameMap();
//    }
//
//    private void drawInitialGameMap() {
//        Map<Coordinates, String> mapBase = new HashMap<>();
//        for (int i = 0; i < this.model.getMapSize(); i++) {
//            for (int j = 0; j < this.model.getMapSize(); j++) {
//                Coordinates cords = new CoordinatesImpl(i, j);
//                mapBase.put(cords, modelObjectToViewId(this.model.getTerrain(cords)));
//            }
//        }
//        this.view.initializeGameMap(mapBase);
//        updateInGameView();
//    }
//
//    @Override
//    public void setRules(final GameRules gameRules) {
//    }
//
//    @Override
//    public void setPlayers(final List<Player> gamePlayers) {
//    }
//    
//    @Override //AMERI: AGGIUNTA.
//    public void createUnit(final int unitLevel) {
//        model.createUnitFromSelectedCity(unitLevel);
//    } 
//
//    private void updateInGameView() {
//        // add the side panel drawing
//        Map<Coordinates, VariableCasePart> grid = generateMapViewFromModel();
//        this.view.updateGameMap(grid);
//        this.view.updateBottomSideMenu(model.getActualSelection());
//        this.view.draw();
//    }
//
//    private Map<Coordinates, VariableCasePart> generateMapViewFromModel() {
//        Map<Coordinates, VariableCasePart> grid = new HashMap<>();
//        int mapSize = this.model.getMapSize();
//        for (int i = 0; i < mapSize; i++) {
//            for (int j = 0; j < mapSize; j++) {
//                Coordinates cords = new CoordinatesImpl(i, j);
//                grid.put(cords, getCase(cords));
//            }
//        }
//        return grid;
//    }
//
//    // gets the case
//    private VariableCasePart getCase(final Coordinates cords) {
//        final Optional<Unit> unit = this.model.getUnit(cords);
//        final Optional<Structure> structure = this.model.getStructure(cords);
//        final Optional<Selection> selection = this.model.getCaseSelection(cords);
//        final VariableCasePartBuilder builder = new VariableCasePartBuilderImpl();
//        if (structure.isPresent()) {
//            builder.setBottom(modelObjectToViewId(structure.get()));
//        }
//        if (unit.isPresent()) {
//            builder.setTop(modelObjectToViewId(unit.get()));
//        }
//        if (selection.isPresent()) {
//            builder.setBorder(modelSelectionToViewId(selection.get()));
//        }
//        return builder.build();
//    }
//
//    @Override
//    public void cellHit(final Coordinates cords) {
//        model.selectCell(cords);
//        updateInGameView();
//    }
//
//    @Override
//    public void update() {
//        updateInGameView();
////        this.topSideMenu.setCurrentPlayer();
//    }
//}
////package controller;
////
////import java.util.HashMap;
////
////import java.util.List;
////import java.util.Map;
////import java.util.Optional;
////
////import model.GameRules;
////import model.ModelController;
////import model.objects.unit.Unit;
////import model.objects.structures.Structure;
////import model.player.Player;
////import model.selection.Selection;
////import sidemenu.top.TopSide;
////import sidemenu.top.TopSideController;
////import sidemenu.top.TopSideControllerImpl;
////import util.Coordinates;
////import util.CoordinatesImpl;
////import view.ViewController;
////import view.map.VariableCasePart;
////import view.map.VariableCasePartBuilder;
////import view.map.VariableCasePartBuilderImpl;
////
////import static controller.ModelToViewConverterUtils.modelObjectToViewId;
////import static controller.ModelToViewConverterUtils.modelSelectionToViewId;
////
/////**
//// * the controller class for the game MVC.
//// */
////public class MainControllerImpl implements MainController {
////
////    private final ViewController view;
////    private final ModelController model;
////    private TopSideController topSideMenu;
////
////    /**
////     * @param view  The view to be attached
////     * @param model The model to be attached
////     */
////    public MainControllerImpl(final ViewController view, final ModelController model) {
////        this.model = model;
////        this.view = view;
////        this.view.setMainControler(this);
////        this.createSideMenu();
////    }
////
////    /**
////     * Initialize the top side menu.
////     */
////    private void createSideMenu() {
////        this.topSideMenu = new TopSideControllerImpl(this.model, new TopSide());
////        this.topSideMenu.addObserver(this);
////    }
////
////    /**{@inheritDoc}**/@Override
////    public void startGame() {
////        drawInitialGameMap();
////    }
////
////    private void drawInitialGameMap() {
////        Map<Coordinates, String> mapBase = new HashMap<>();
////        for (int i = 0; i < this.model.getMapSize(); i++) {
////            for (int j = 0; j < this.model.getMapSize(); j++) {
////                Coordinates cords = new CoordinatesImpl(i, j);
////                mapBase.put(cords, modelObjectToViewId(this.model.getTerrain(cords)));
////            }
////        }
////        this.view.initializeGameMap(mapBase);
////        updateInGameView();
////    }
////
////    /**{@inheritDoc}**/@Override
////    public void setRules(final GameRules gameRules) {
////    }
////
////    /**{@inheritDoc}**/@Override
////    public void setPlayers(final List<Player> gamePlayers) {
////    }
////    
////    /**{@inheritDoc}**/@Override //AMERI: AGGIUNTA.
////    public void createUnit(final int unitLevel) {
////        model.createUnitFromSelectedCity(unitLevel);
////    } 
////
////    private void updateInGameView() {
////        // add the side panel drawing
////        Map<Coordinates, VariableCasePart> grid = generateMapViewFromModel();
////        this.view.updateGameMap(grid);
////        this.view.updateBottomSideMenu(model.getActualSelection());
////        this.view.draw();
////    }
////
////    private Map<Coordinates, VariableCasePart> generateMapViewFromModel() {
////        Map<Coordinates, VariableCasePart> grid = new HashMap<>();
////        int mapSize = this.model.getMapSize();
////        for (int i = 0; i < mapSize; i++) {
////            for (int j = 0; j < mapSize; j++) {
////                Coordinates cords = new CoordinatesImpl(i, j);
////                grid.put(cords, getCase(cords));
////            }
////        }
////        return grid;
////    }
////
////    // gets the case
////    private VariableCasePart getCase(final Coordinates cords) {
////        final Optional<Unit> unit = this.model.getUnit(cords);
////        final Optional<Structure> structure = this.model.getStructure(cords);
////        final Optional<Selection> selection = this.model.getCaseSelection(cords);
////        final VariableCasePartBuilder builder = new VariableCasePartBuilderImpl();
////        if (structure.isPresent()) {
////            builder.setBottom(modelObjectToViewId(structure.get()));
////        }
////        if (unit.isPresent()) {
////            builder.setTop(modelObjectToViewId(unit.get()));
////        }
////        if (selection.isPresent()) {
////            builder.setBorder(modelSelectionToViewId(selection.get()));
////        }
////        return builder.build();
////    }
////
////    /**{@inheritDoc}**/@Override
////    public void cellHit(final Coordinates cords) {
////        model.selectCell(cords);
////        updateInGameView();
////    }
////
////    /**{@inheritDoc}**/@Override
////    public void update() {
////        updateInGameView();
////        this.topSideMenu.setCurrentPlayer();
////    }
////}
//>>>>>>> 8f4a7648cde8c8e554f46d091e1f19210cf32f60

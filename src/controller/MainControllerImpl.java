package controller;

import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import javafx.geometry.Point2D;
import model.Cell;
import model.CellImpl;
import model.ModelController;
import model.objects.GameObject;
import model.objects.Pg;
import model.objects.Terrain;
import model.player.Player;
import util.Coordinates;
import util.CoordinatesImpl;
import view.Case;
import view.CaseBuilder;
import view.CaseBuilderImpl;
import view.Selection;
import view.ViewController;

import static controller.ModelToViewConverter.modelIdToViewId;
import static controller.ModelToViewConverter.modelSelectionToViewId;

public class MainControllerImpl implements MainController {
	
	private final view.ViewController view;
	private final ModelController model;

	public MainControllerImpl(ViewController view, ModelController model) {
		this.model = model;
		this.view = view;
		this.view.setMainControler(this);
	}

	// faccio partire il gioco con 2 giocatori tribu A e B
	public void startNewGame(List<Player> gamePlayers, GameRules gameRules) {
		model.setPlayers(gamePlayers);
		model.setRules(gameRules);
		model.startGame(); //factory method
		updateInGameView();
	}
	
	private void updateInGameView() {
		Map<Coordinates, Case> grid = new HashMap<>();
		int mapSize = this.model.getMapSize();
		for(int i = 0; i < mapSize; i++) {
			for(int j = 0; j < mapSize; j++) {
				Coordinates cords = new CoordinatesImpl(i, j);
				grid.put(cords, getCase(cords));
				} 
			}
		this.view.drawGameView(grid); 
	}

	@Override
	public void startApplication() {
		this.model.startGame();
		updateInGameView();
	}
	
	private Case getCase(final Coordinates cords) {
		Optional<GameObject> pg = this.model.getPg(cords);
		GameObject terrain = this.model.getTerrain(cords);
		Optional<Selection> selection = this.model.getSelection(cords);
		CaseBuilder builder = new CaseBuilderImpl(modelIdToViewId(terrain.getId()));
		if(pg.isPresent()) {
			builder.setTopLayer(modelIdToViewId(pg.get().getId()));
		}
		if(selection.isPresent()) {
			builder.setBorder(modelSelectionToViewId(selection.get()));
		}
		return builder.build();
	}

	@Override
	public void cellHit(Coordinates cords) {
		model.selectCell(cords);
		updateInGameView();
	}

}

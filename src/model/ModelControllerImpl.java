package model;

import util.*;
import view.Selection;

import java.util.*;

import controller.GameRules;
import javafx.util.Pair;
import model.objects.GameObject;
import model.objects.GameObjectFactory;
import model.objects.GameObjectFactoryImpl;
import model.objects.Pg;
import model.objects.Terrain;
import model.player.Player;

public class ModelControllerImpl implements ModelController {

	private Optional<List<Player>> players;
	private Optional<GameRules> rules;
	private final int mapSize = 15;//to be retrieved from rules

	private final Map<Coordinates, Cell> map;
	private Optional<Pair<Coordinates, GameObject>> actualSelection;
	private GameObjectFactory gameObjectFactory = new GameObjectFactoryImpl();

	public ModelControllerImpl() {
		this.map = new HashMap<>();
		this.actualSelection = Optional.empty();
		//map size and cells content will be retrieved from rules, random won't exist
		int mapSize = this.mapSize;
		Random rand = new Random();
		for(int i = 0; i < mapSize; i++) {
			for(int j = 0; j < mapSize; j++) {
				Terrain terrain = (Terrain) gameObjectFactory.generateTerrain(new GameObject.Id("empty_case"));
				Coordinates cords = new CoordinatesImpl(i, j);
				Cell cell = new CellImpl(terrain);
				if(rand.nextBoolean()) {
					Pg pg = (Pg)gameObjectFactory.generatePg(new GameObject.Id("soldier_t"));
					cell.setPg(pg);
				} 
				this.map.put(cords, cell);
			}
		}
	}

	@Override
	public void startGame() {

	}

	@Override
	public void setPlayers(List<Player> gamePlayers) {
		// TODO Auto-generated method stub
	}

	@Override
	public void setRules(GameRules gameRules) {
		// TODO Auto-generated method stub
	}

	@Override
	public void selectCell(Coordinates cords) { //TODO da rendere più leggibile
		Cell cell = this.map.get(cords);
		Optional<Pg> pg = cell.getPg();
		if (!this.actualSelection.isPresent() || (!this.actualSelection.get().getKey().equals(cords)
				&& this.actualSelection.get().getValue() instanceof Terrain)) {
			if (pg.isPresent()) {
				this.actualSelection = Optional.of(new Pair<>(cords, pg.get()));
			} else {
				this.actualSelection = Optional.of(new Pair<>(cords, cell.getTerrain()));
			}
		} else {
			if (cords.equals(this.actualSelection.get().getKey())) { // fare metodo get action che ritorna enum move,
				// atack, selectPG, selectTerrain, unselect
				if (this.actualSelection.get().getValue().equals(pg.get())) {
					this.actualSelection = Optional.of(new Pair<>(cords, cell.getTerrain()));
				} else {
					this.actualSelection = Optional.empty();
				}
			} else {
				Coordinates selectionCords = this.actualSelection.get().getKey();
				Pg selectionPg = (Pg)this.actualSelection.get().getValue();
				this.actualSelection = Optional.empty();
				int distance = computeDistance(selectionCords, cords);
				// attack move nothing 
				if(selectionPg.isInMovementRange(distance)){
					if(pg.isPresent() && selectionPg.isInAttackRange(distance)) {
						fight(new Pair<>(selectionCords,selectionPg), new Pair<>(cords,(Pg)pg.get()));
					} else {
						movePg(selectionCords, cords);
					}
					this.actualSelection = Optional.empty();
				} else {
					if (pg.isPresent()) {
						this.actualSelection = Optional.of(new Pair<>(cords, pg.get()));
					} else {
						this.actualSelection = Optional.of(new Pair<>(cords, cell.getTerrain()));
					}
				}
			}
		}
	}

	//TODO 
	private int computeDistance(Coordinates c1, Coordinates c2) {
		return 0;
	}

	private void movePg(Coordinates from, Coordinates to) {
		if(!this.map.get(from).getPg().isPresent() || this.map.get(to).getPg().isPresent()) {
			throw new IllegalArgumentException();
		}
		this.map.get(to).setPg(this.map.get(from).getPg().get());
		this.map.get(from).removePg();
	}

	//TODO iniseme a move da mettere in classe separata, per combattimento
	private void fight(Pair<Coordinates, Pg> attacker, Pair<Coordinates, Pg> defender) {
		Pg defenderPg = defender.getValue();
		Pg attackerPg = attacker.getValue();
		defenderPg.takeDamage(attackerPg.getAttack());
		if(defenderPg.isDead()) {
			removePg(defender.getKey());
			if(attackerPg.moveOnKill()){
				movePg(attacker.getKey(), defender.getKey());
			}
		} else {
			attackerPg.takeDamage(defenderPg.getAttack());
			if(attackerPg.isDead()) {
				removePg(attacker.getKey());
			}
		}
	}

	private void removePg(Coordinates cords) {
		if(!this.map.get(cords).getPg().isPresent()) {
			throw new IllegalArgumentException();
		}
		this.map.get(cords).removePg();
	}

	@Override
	public Optional<GameObject> getPg(Coordinates cords) {
		return this.map.get(cords).getPg().isPresent() ? Optional.of((GameObject)this.map.get(cords).getPg().get()) : Optional.empty();
	}

	@Override
	public GameObject getTerrain(Coordinates cords) {
		return this.map.get(cords).getTerrain();
	}

	//TODO
	@Override
	public Optional<Selection> getSelection(Coordinates cords) {
		if(!this.actualSelection.isPresent() || !this.actualSelection.get().getKey().equals(cords)) {
			return Optional.empty();
		} else {
			return Optional.of(this.actualSelection.get().getValue() instanceof Pg ? Selection.PG : Selection.TERRAIN);
		}
	}

	@Override
	public int getMapSize() {
		return this.mapSize;
	}

	@Override
	public boolean isAttackCase(Coordinates cords) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isMovementCase(Coordinates cords) {
		// TODO Auto-generated method stub
		return false;
	}

}

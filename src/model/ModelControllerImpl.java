package model;

import view.Selection;

import javafx.util.Pair;
import model.objects.GameObject;
import model.objects.Terrain;
import model.objects.races.HumansRace;
import model.objects.races.OrcsRace;
import model.objects.unit.SoldierUnit;
import model.objects.unit.Unit;
import model.player.Player;
import util.Coordinates;
import util.CoordinatesImpl;

import static util.Coordinates.distance;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

/**
 * the model of the game MVC.
 */
public class ModelControllerImpl implements ModelController {

	private final int mapSize = 15; // to be retrieved from rules, won't exist

	private Optional<Pair<Coordinates, GameObject>> actualSelection;
	private final GameMap map;

	/**
	 * the Game constructor.
	 */
	public ModelControllerImpl() {
		int maxPg = 100;
		int actual = 0;
		this.map = new BasicGameMap(mapSize);
		this.actualSelection = Optional.empty();
		// map size and cells content will be retrieved from rules, random won't exist
		// this part --------
		int mapSize = this.mapSize;
		Random rand = new Random();
		for (int i = 0; i < mapSize; i++) {
			for (int j = 0; j < mapSize; j++) {
				Coordinates cords = new CoordinatesImpl(i, j);
				if (rand.nextBoolean() && actual < maxPg) {
					Unit unit = new SoldierUnit("Soldier", 5, 10, 1, 4, false);
					this.map.setUnit(cords, unit);
					actual++;
				}
			}
		}
		// won't exist ----------
	}

	@Override
	public void startGame() {

	}

	public void nextTurn() {
		// TODO resetAllUnits(); so that they can act again
	}

	@Override
	public void setPlayers(final List<Player> gamePlayers) {
		// TODO Auto-generated method stub
	}

	@Override
	public void setRules(final GameRules gameRules) {
		// TODO Auto-generated method stub
	}

	// TODO modify movements and attack so that thei reselect in function of where
	// they landed, after movement check attack
	@Override
	public void selectCell(final Coordinates cords) {
		Optional<Unit> newPg = this.map.getUnit(cords);
		Terrain newTerrain = this.map.getTerrain(cords);
		Optional<Selection> newSelection = getSelection(cords);
		if (!newSelection.isPresent()) {
			setActualSelection(cords, newPg.isPresent() ? newPg.get() : newTerrain);
		} else {
			Coordinates actualCords = this.actualSelection.get().getKey();
			switch (newSelection.get()) {
			case PG:
				setActualSelection(actualCords, this.map.getTerrain(cords));
				break;
			case TERRAIN:
				this.actualSelection = Optional.empty();
				break;
			case MOVEMENT:
				move(cords);
				break;
			case ATTACK:
				attack(cords);
				break;

			default:
				throw new IllegalStateException();
			}
		}
	}

	// TODO modificare per veicoli e attivazione terreno
	// the selected unit moves to coordinates "to"
	private void move(final Coordinates to) {
		if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Unit)) {
			throw new IllegalStateException();
		}
		Unit selectedUnit = (Unit) this.actualSelection.get().getValue();
		Coordinates selectedCords = this.actualSelection.get().getKey();
		if (this.map.getUnit(to).isPresent()) {
			throw new IllegalArgumentException();
		}
		if (!selectedUnit.isMoved() && !selectedUnit.hasAttacked()) {
			selectedUnit.setMovement(true);
			replaceUnitOnMap(selectedCords, to);
			updateUnitSelection(to, selectedUnit);
		}
	}

	// the selected unit attacks the unit on the coordinates defender.
	// attacker and defender fight, if the defender die, if the attacker moves on
	// kill it moves to the defender's position
	private void attack(final Coordinates defenderCords) {
		if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Unit)) {
			throw new IllegalStateException();
		}
		if (!this.map.getUnit(defenderCords).isPresent()) {
			throw new IllegalArgumentException();
		}
		Unit attackerUnit = (Unit) this.actualSelection.get().getValue();
		Coordinates attackerCords = this.actualSelection.get().getKey();
		Unit defenderUnit = this.map.getUnit(defenderCords).get();
		if (!attackerUnit.hasAttacked()) {
			attackerUnit.setAttack(true);
			defenderUnit.takeDamage(attackerUnit.getStrength());
			if (defenderUnit.isDead()) {
				removeUnit(defenderCords);
				if (attackerUnit.moveOnKill()) {// && destinationCase.getTerrain.canStep(attackerPg)
					replaceUnitOnMap(attackerCords, defenderCords);
					updateUnitSelection(defenderCords, attackerUnit);
				} else {
					updateUnitSelection(attackerCords, attackerUnit);
				}
			} else {
				attackerUnit.takeDamage(defenderUnit.getStrength());
				if (attackerUnit.isDead()) {
					removeUnit(attackerCords);
					this.actualSelection = Optional.empty();
				}
				updateUnitSelection(attackerCords, attackerUnit);
			}
		}
	}

	// updates the selction of the pg after performing an action with it, if can
	// move update cords, else reset
	private void updateUnitSelection(final Coordinates cords, final Unit unit) {
		if (!this.actualSelection.isPresent() || !(this.actualSelection.get().getValue() instanceof Unit)) {
			throw new IllegalStateException();
		}
		if (!unit.hasAttacked()) {
			this.actualSelection = Optional.empty();
		} else {
			setActualSelection(cords, unit);
		}
	}

	private void setActualSelection(final Coordinates cords, final GameObject gameObject) {
		this.actualSelection = Optional.of(new Pair<>(cords, gameObject));
	}

	// pg placed on from will be replaced in to "from" to "to"
	private void replaceUnitOnMap(final Coordinates from, final Coordinates to) {
		if (!this.map.getUnit(from).isPresent() || this.getUnit(to).isPresent()) {
			throw new IllegalArgumentException();
		}
		this.map.setUnit(to, this.map.getUnit(from).get());
		this.map.removeUnit(from);
	}

	// removes the pg on the cell in position cords
	private void removeUnit(final Coordinates cords) {
		if (!this.map.getUnit(cords).isPresent()) {
			throw new IllegalArgumentException();
		}
		this.map.removeUnit(cords);
	}

	@Override
	public Optional<GameObject> getUnit(final Coordinates cords) {
		return this.map.getUnit(cords).isPresent() ? Optional.of((GameObject) this.map.getUnit(cords).get())
				: Optional.empty();
	}

	@Override
	public GameObject getTerrain(final Coordinates cords) {
		return this.map.getTerrain(cords);
	}

	@Override
	public Optional<Selection> getSelection(final Coordinates cords) {
		if (!this.actualSelection.isPresent() || !this.actualSelection.get().getKey().equals(cords)) {
			if (this.actualSelection.isPresent()) {
				if (isAttackCase(cords)) {
					return Optional.of(Selection.ATTACK);
				} else if (isMovementCase(cords)) {
					return Optional.of(Selection.MOVEMENT);
				}
			}
			return Optional.empty();
		} else {
			return Optional
					.of(this.actualSelection.get().getValue() instanceof Unit ? Selection.PG : Selection.TERRAIN);
		}
	}

	@Override
	public int getMapSize() {
		return this.mapSize;
	}

	// TODO da modificare
	private boolean isAttackCase(final Coordinates cords) {
		if (this.actualSelection.isPresent() && this.actualSelection.get().getValue() instanceof Unit
				&& this.map.getUnit(cords).isPresent()) {
			Unit selectedPg = (Unit) actualSelection.get().getValue();
			return distance(cords, actualSelection.get().getKey()) <= selectedPg.getAttackRange();
		}
		return false;
	}

	// TODO da modificare
	private boolean isMovementCase(final Coordinates cords) {
		if (this.actualSelection.isPresent() && this.actualSelection.get().getValue() instanceof Unit
				&& !this.map.getUnit(cords).isPresent()) {
			Unit selectedPg = (Unit) actualSelection.get().getValue();
			return distance(cords, actualSelection.get().getKey()) <= selectedPg.getMovementRange();
		}
		return false;
	}

	// TODO se una di quelle a distanza 1 è movement case
	private boolean isTransitonCase(final Coordinates cords) {
		return false;
	}

	@Override
	public Optional<GameObject> getActualSelection() {
		return this.actualSelection.isPresent() ? Optional.of(this.actualSelection.get().getValue()) : Optional.empty();
	}

}

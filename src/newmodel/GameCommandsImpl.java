package newmodel;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javafx.util.Pair;
import model.Cost;
import model.GameRules;
import model.LastAliveGameMode;
import model.TurnManager;
import model.TurnManagerImpl;
import model.managers.ResourceManager;
import model.managers.ResourceManagerImpl;
import model.managers.SkillTreeManager;
import model.managers.SkillTreeMenagerImpl;
import model.map.GameMapFactoryImpl;
import model.map.ModifiableGameMap;
import model.objects.GameObject;
import model.objects.structures.City;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
import model.player.PlayerImpl;
import model.player.skilltree.SkillTreeAttribute;
import model.player.skilltree.UnitLevel;
import model.races.ElvesRace;
import model.races.HumansRace;
import model.races.OrcsRace;
import model.races.SkeletonsRace;
import util.Coordinates;

public class GameCommandsImpl implements GameCommands {

	private Optional<Pair<Coordinates, GameObject>> actualSelection;
	private final GameRules rules;
	private final TurnManager turnManager;
	private final ResourceManager resources;
	private final SkillTreeManager skillTreesManager;
	private final ModifiableGameMap map;

	private final ModelController

    /**
     * the Game constructor.
     */
    public GameCommandsImpl() {
        this.rules = LastAliveGameMode.getLastAliveGameMode();
        GameMapFactoryImpl mapFactory = new GameMapFactoryImpl();
        // this.players = TODO will be retrieved from the selection menu
        final List<Player> players = new LinkedList<>();
        players.add(new PlayerImpl("Andrea", 1, new HumansRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("Kekko", 2, new OrcsRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("Antonio", 3, new ElvesRace(), this.rules.generateObjective()));
        players.add(new PlayerImpl("ScarligaMerluz", 4, new SkeletonsRace(), this.rules.generateObjective()));
        this.skillTreesManager = new SkillTreeMenagerImpl(players);
        this.map = mapFactory.gameMapWithIslands(this.rules.getMapSize(), new HashSet<>(players),
                this.skillTreesManager);
        this.turnManager = new TurnManagerImpl(players, this.map);
        this.resources = new ResourceManagerImpl(players, this.rules.getInitialValues(), this.rules.getMaxValues());
        this.actualSelection = Optional.empty();
    }

	@Override
	public Pair<Integer, Integer> getMapSize() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Terrain getTerrain(Coordinates cords) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Structure> getStructure(Coordinates cords) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Unit> getUnit(Coordinates cords) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Map<Coordinates, List<GameObject>> toMap() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void nextTurn() {
		// TODO Auto-generated method stub

	}

	@Override
	public void endGame(Player winner) {
		// TODO Auto-generated method stub

	}

	@Override
	public Player getCurrentPlayer() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getPlayerInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void moveUnit(Coordinates from, Coordinates to) {
		// TODO Auto-generated method stub

	}

	@Override
	public Optional<Coordinates> makeUnitFight(Coordinates attackerCords, Coordinates defenderCords) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Set<Coordinates> getValidUnitMovements(Coordinates unitCords) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Set<Coordinates> getValidUnitAttacks(Coordinates unitCords) {
		// TODO Auto-generated method stub
		return null;
	}

	/** {@inheritDoc} **/
	@Override
	public void createUnitFromCity(Unit unit, Coordinates cityPosition) {
		if (canCreateUnitFromCity(unit, cityPosition)) {
			this.map.setUnit(cityPosition, unit);
			applyCost(unit.getCost());
		} else {
			throw new IllegalStateException();
		}
	}

	@Override
	public boolean canCreateUnitFromCity(final Unit unit, final Coordinates cityPosition) {
		return verifyCity(cityPosition) 
				&& ((!unit.getCost().getCost().isPresent()
						|| (unit.getCost().getCost().isPresent() && unit.getCost().getCost().get().entrySet().stream()
						.filter(e -> (this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
								.containsKey(e.getKey()))
								&& ((e.getKey().getName().equals("Population")) && (this.resources
										.getPlayerMaxResourceMap(this.turnManager.getTurnPlayer()).get(e.getKey())
										- this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
												.get(e.getKey())) >= e.getValue())
								|| (!(e.getKey().getName().equals("Population"))
										&& this.resources.getPlayerResourceMap(this.turnManager.getTurnPlayer())
												.get(e.getKey()) >= e.getValue()))
						.collect(Collectors.toList()).size() == cost.getCost().get().size())));
	}

	private boolean verifyCity(final Coordinates cityPosition) { //TODO: VERIFICA SE VA BENE COSi'. city posistion serve veramente??
		return this.actualSelection.get().getValue().getOwner().isPresent()
				&& this.actualSelection.get().getKey().equals(cityPosition)
				&& this.actualSelection.get().getValue().hasComplexDescription()
				&& getCurrentPlayer().equals(this.actualSelection.get().getValue().getOwner().get());
	}

	private void applyCost(final Cost cost) {
		if (cost.getCost().isPresent()) {
			cost.getCost().get().entrySet().forEach(e -> {
				if (e.getKey().getName().equals("Population")) {
					resources.increaseResource(getCurrentPlayer(), e.getKey(), e.getValue(), 0);
				} else {
					resources.decreaseResource(getCurrentPlayer(), e.getKey(), e.getValue());
				}
			});
		}
	}

	/** {@inheritDoc} **/
	@Override
	public List<Unit> getPossibleUnit() {
		final List<SkillTreeAttribute> attributes = this.skillTreesManager.getAllPlayerAttributes(getCurrentPlayer());
		if (attributes.stream().filter(a -> a instanceof UnitLevel).findFirst().isPresent()) {
			return defend(((UnitLevel) (attributes.stream().filter(a -> a instanceof UnitLevel).findFirst().get()))
					.getPossibleUnit(getCurrentPlayer()));
		} else {
			throw new IllegalStateException();
		}
	}

	/** {@inheritDoc} **/
	@Override
	public List<SkillTreeAttribute> getSkillTreeUpgradableAttribute() {
		return defend(skillTreesManager.getUpgradeblePlayerAttributes(getCurrentPlayer()));
	}

	/** {@inheritDoc} **/
	@Override
	public void upgradeAttribute(SkillTreeAttribute attribute) {
		if (attribute.canUpgrade()) {
			applyCost(attribute.getCost());
			attribute.upgrade();
		}
	}
}

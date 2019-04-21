package newmodel;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import controller.SelectionControllerImpl;
import controller.selection.GameObjectSelection;
import controller.selection.Selection;
import controller.selection.SelectionController;
import javafx.util.Pair;
import model.GameRules;
import model.LastAliveGameMode;
import model.objects.GameObject;
import model.objects.structures.City;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
import model.player.skilltree.SkillTreeAttribute;
import util.Coordinates;

public class GameCommandsUsingSelectionImpl implements GameCommandsUsingSelection {

    private final GameCommands gameCommands;
    private final SelectionController selection;

    public GameCommandsUsingSelectionImpl(final List<Player> players, final GameRules gameMode) {
        this.gameCommands = new GameCommandsImpl(players, gameMode);
        this.selection = new SelectionControllerImpl(gameCommands);
    }

    @Override
    public void selectPosition(Coordinates cords) {
        this.selection.selectPosition(cords);
    }

    @Override
    public Optional<Selection> getCaseSelection(Coordinates cords) {
        return this.selection.getCaseSelection(cords);
    }

    @Override
    public Optional<Pair<Coordinates, GameObject>> getActualSelection() {
        return this.selection.getActualSelection();
    }

    @Override
    public void select(Coordinates cords, GameObjectSelection selection) {
        this.selection.select(cords, selection);
    }

    @Override
    public Pair<Integer, Integer> getMapSize() {
        return this.gameCommands.getMapSize();
    }

    @Override
    public Terrain getTerrain(Coordinates cords) {
        return this.gameCommands.getTerrain(cords);
    }

    @Override
    public Optional<Structure> getStructure(Coordinates cords) {
        return this.gameCommands.getStructure(cords);
    }

    @Override
    public Optional<Unit> getUnit(Coordinates cords) {
        return this.gameCommands.getUnit(cords);
    }

    @Override
    public Map<Coordinates, List<GameObject>> toMap() {
        return this.gameCommands.toMap();
    }

    @Override
    public List<Unit> getPossibleUnit() {
        return this.gameCommands.getPossibleUnit();
    }

    @Override
    public List<SkillTreeAttribute> getSkillTreeUpgradableAttribute() {
        return this.gameCommands.getSkillTreeUpgradableAttribute();
    }

    @Override
    public void upgradeAttribute(SkillTreeAttribute attribute) {
        this.gameCommands.upgradeAttribute(attribute);
    }

    @Override
    public void nextTurn() {
        this.resetSelection();
        this.gameCommands.nextTurn();
    }

    @Override
    public Optional<Player> getWinnerPlayer() {
        return this.gameCommands.getWinnerPlayer();
    }

    @Override
    public Player getCurrentPlayer() {
        return this.gameCommands.getCurrentPlayer();
    }

    @Override
    public String getPlayerInfo() {
        return this.gameCommands.getPlayerInfo();
    }

    /** {@inheritDoc} **/
    @Override
    public void createUnitFromSelectedCity(final Unit unit) {
        if (isActualSelectionInstanceOfCity()) {
            this.gameCommands.createUnitFromCity(unit, this.getActualSelection().get().getKey());
        } else {
            throw new IllegalArgumentException();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canCreateUnit(final Unit unit) {
        return this.gameCommands.canCreateUnitFromCity(unit, this.getActualSelection().get().getKey());
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canSelectedCityCreate() {
        return isActualSelectionInstanceOfCity()
                && this.gameCommands.canCityCreate(this.getActualSelection().get().getKey());
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canUpgradeAttribute(final SkillTreeAttribute attributeToUpgrade) {
        return this.gameCommands.canUpgradeAttribute(attributeToUpgrade);
    }

    private boolean isActualSelectionInstanceOfCity() {
        return this.getActualSelection().isPresent() && (this.getActualSelection().get().getValue() instanceof City);
    }

    /** {@inheritDoc} **/
    @Override
    public void resetSelection() {
        this.selection.resetSelection();
    }

    /** {@inheritDoc} **/
    @Override
    public List<Player> getPlayerList() {
        return this.gameCommands.getPlayerList();
    }

    /** {@inheritDoc} **/
    @Override
    public GameRules getGameRules() {
        return this.gameCommands.getGameRules();
    }

}

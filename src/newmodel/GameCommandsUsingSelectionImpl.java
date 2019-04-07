package newmodel;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import controller.selection.GameObjectSelection;
import controller.selection.Selection;
import javafx.util.Pair;
import model.objects.GameObject;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
import model.player.skilltree.SkillTreeAttribute;
import util.Coordinates;

public class GameCommandsUsingSelectionImpl implements GameCommandsUsingSelection {

    private final GameCommands gameCommands;

    public GameCommandsUsingSelectionImpl() {
        this.gameCommands = new GameCommandsImpl();
    }

    @Override
    public void selectPosition(Coordinates cords) {
        // TODO Auto-generated method stub

    }

    @Override
    public Optional<Selection> getCaseSelection(Coordinates cords) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Optional<Pair<Coordinates, GameObject>> getActualSelection() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void select(Coordinates cords, GameObjectSelection selection) {
        // TODO Auto-generated method stub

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
    public List<Unit> getPossibleUnit() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<SkillTreeAttribute> getSkillTreeUpgradableAttribute() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean canUpgrade(SkillTreeAttribute attributeToUpgrade) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void upgradeAttribute(SkillTreeAttribute attribute) {
        // TODO Auto-generated method stub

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
    public void createUnitFromSelectedCity(Unit unit) {
        // TODO Auto-generated method stub

    }

    @Override
    public boolean canCreateUnit(Unit unit) {
        // TODO Auto-generated method stub
        return false;
    }

}

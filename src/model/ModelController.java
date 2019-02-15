package model;

import java.util.List;
import java.util.Optional;

import controller.GameRules;
import model.objects.GameObject;
import model.player.Player;
import util.Coordinates;
import view.Selection;

/**
 * Used by the main controller to get information about the map status and to
 * give model commands.
 */
public interface ModelController {

    /**
     * starts a new game, build(), to polace in the controller, now initialisez the
     * map, in the future it will happen in the constructor.
     */
    void startGame();

    /**
     * if not called default.
     * 
     * @param gamePlayers
     */
    void setPlayers(List<Player> gamePlayers);

    /**
     * if not called default.
     * 
     * @param gameRules
     */
    void setRules(GameRules gameRules);

    /**
     * tells the model a cell has been selected and to arragne itself in funciton of
     * it.
     * 
     * @param cords
     */
    void selectCell(Coordinates cords);

    /**
     * used by the controller to draw the view.
     * 
     * @param cords
     */
    Optional<GameObject> getPg(Coordinates cords);//Pg

    GameObject getTerrain(Coordinates cords);//Terrain

    /**
     * 
     * @param cords
     * @return the selction of the case
     */
    Optional<Selection> getSelection(Coordinates cords);

    public int getMapSize();

    public Optional<GameObject> getActualSelection();

    public void nextTurn();
}

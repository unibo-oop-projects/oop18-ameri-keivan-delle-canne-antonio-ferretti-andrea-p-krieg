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
     * map, in the future it will happen in the constructor
     */
    public void startGame();

    /**
     * if not called default
     */
    public void setPlayers(List<Player> gamePlayers);

    /**
     * if not called default.
     */
    public void setRules(GameRules gameRules);

    /**
     * tells the model a cell has been selected and to arragne itself in funciton of
     * it
     */
    void selectCell(Coordinates cords);

    /**
     * used by the controller to draw the view.
     */
    Optional<GameObject> getPg(Coordinates cords);

    public GameObject getTerrain(Coordinates cords);

    public Optional<Selection> getSelection(Coordinates cords);// top layer(pg), bottom layer, none

    public int getMapSize();
    
    public Optional<GameObject> getActualSelection();
}

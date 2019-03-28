package startgamemenu.controller;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import model.races.Race;
import startgamemenu.model.StartGameMenuModel;
import startgamemenu.view.StartGameMenuView;

/**
 * controller del menu che appare prima di iniziare la partita.
 */
public class StartGameMenuControllerImpl implements StartGameMenuController {

    private final StartGameMenuView view;
    private final StartGameMenuModel model;

    /**
     * 
     * @param view  the view where it will get the input
     * 
     * @param model the model that handles the response on relatives actions
     */
    public StartGameMenuControllerImpl(final StartGameMenuView view, final StartGameMenuModel model) {
        this.model = model;
        this.view = view;
        this.view.setController(this);
    }

    /**{@inheritDoc}**/@Override
    public void showMenu() {
        this.view.draw();
    }

    /**{@inheritDoc}**/@Override// DEVO PASSARE UNA COPIA DIFENSIVA DEI GIOCATORI
    public void startGame() {
        this.model.startGame();
    }

    /**{@inheritDoc}**/@Override
    public int getMinimumPlayers() {
        return model.getMinimumPlayers();
    }

    /**{@inheritDoc}**/@Override
    public int getMaximumPlayers() {
        return model.getMaximumPlayers();
    }

    /**{@inheritDoc}**/@Override
    public void setCurrentPlayers(final int currentPlayers) {
        model.setCurrentPlayers(currentPlayers);
    }

    /**{@inheritDoc}**/@Override
    public int getCurrentPlayers() {
        return model.getPlayerNumber();
    }

    /**{@inheritDoc}**/@Override
    public List<String> getRaceNameList() {
        return model.getRaceNameList();
    }

    /**{@inheritDoc}**/@Override
    public boolean verify(final int id, final String name, final String raceName) {
        return (!checkEmptyOrNullStr(name) && !checkEmptyOrNullStr(raceName))
                ? model.canAddThePlayer(id, name, raceName)
                : false;
    }

    private boolean checkEmptyOrNullStr(final String string) {
        return string == null || string.isEmpty();
    }

    /**{@inheritDoc}**/@Override
    public boolean canStartGame() {
        return model.canStart();
    } 

}

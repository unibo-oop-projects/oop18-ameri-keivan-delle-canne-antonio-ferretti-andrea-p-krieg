package startgamemenu.controller;

import java.util.List;

import javafx.stage.Stage;
import startgamemenu.model.StartGameMenuModel;
import startgamemenu.view.StartGameMenuView;
import util.WindowLauncherUtils;

/**
 * controller del menu che appare prima di iniziare la partita.
 */
public class StartGameMenuControllerImpl implements StartGameMenuController {

    private final StartGameMenuView view;
    private final StartGameMenuModel model;
    private final Stage stage;

    /**
     * 
     * @param view  the view where it will get the input
     * 
     * @param model the model that handles the response on relatives actions
     */
    public StartGameMenuControllerImpl(final Stage stage, final StartGameMenuView view, final StartGameMenuModel model) {
        this.model = model;
        this.view = view;
        this.view.setController(this);
        this.stage = stage;
    }

    /**{@inheritDoc}**/@Override
    public void showMenu() {
        this.view.draw();
    }

    /**{@inheritDoc}**/@Override// DEVO PASSARE UNA COPIA DIFENSIVA DEI GIOCATORI
    public void startGame() {
        if (this.canStartGame()) {
            try {
                WindowLauncherUtils.gameWithSideMenu(stage, this.model.getPlayers());
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalStateException();
        }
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

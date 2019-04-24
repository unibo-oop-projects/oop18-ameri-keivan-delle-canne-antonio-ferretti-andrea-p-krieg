package application;

import java.util.LinkedList;
import java.util.List;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.util.Pair;
import model.gamerules.OwnCitiesGameMode;
import model.player.Player;
import model.player.PlayerImpl;
import model.races.ElvesRace;
import model.races.HumansRace;
import util.MenuVariablesUtils;
import util.WindowLauncherUtils;

/**
 * Class that starts the application.
 */
public class Main extends Application {

    /**{@inheritDoc}**/@Override
    public void start(final Stage stage) throws Exception {
        final List<Player> players = new LinkedList<>();
        players.add(new PlayerImpl("Andrea", 1, new HumansRace(), OwnCitiesGameMode.getOwnCitiesGameMode().generateObjective()));
        players.add(new PlayerImpl("Franco", 2, new ElvesRace(), OwnCitiesGameMode.getOwnCitiesGameMode().generateObjective()));
        WindowLauncherUtils.gameWithSideMenu(new Pair<Double, Double>(MenuVariablesUtils.HEIGHT_DEFAULT, MenuVariablesUtils.WIDTH_DEFAULT), players, OwnCitiesGameMode.getOwnCitiesGameMode());
    }

    /**
     * The main method.
     * 
     * @param args not used
     */
    public static void main(final String[] args) {
        launch(args);
    }

}

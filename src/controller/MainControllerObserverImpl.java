package controller;

import java.util.ArrayList;
import java.util.List;
import view.MainView;

/**
 * The controller that updates every controller linked.
 */
public class MainControllerObserverImpl implements MainControllerObserver {

    private final MainView mainView;
    private final List<SecondaryController> secondaryControllers;

    /**
     * @param mainView the main view
     */
    public MainControllerObserverImpl(final MainView mainView) {
        this.secondaryControllers = new ArrayList<>();
        this.mainView = mainView;
    }

    /**{@inheritDoc}**/@Override
    public void update() {
        secondaryControllers.forEach(c -> c.update());
        mainView.update();
    }

    /**{@inheritDoc}**/@Override
    public void addController(final SecondaryController controller) {
        this.secondaryControllers.add(controller);
    }

}

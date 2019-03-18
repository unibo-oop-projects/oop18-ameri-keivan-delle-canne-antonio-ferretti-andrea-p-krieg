package controller;

import java.util.ArrayList;
import java.util.List;

import view.MainView;

public class MainControllerObserverImpl implements MainControllerObserver {

    private MainView mainView;
    private final List<SecondaryController> secondaryControllers;

    public MainControllerObserverImpl(MainView mainView) {
        this.secondaryControllers = new ArrayList<>();
        this.mainView = mainView;
    }

    @Override
    public void update() {
        secondaryControllers.forEach(c -> c.update());
        mainView.update();
    }

    @Override
    public void addController(SecondaryController controller) {
        this.secondaryControllers.add(controller);
    }

}

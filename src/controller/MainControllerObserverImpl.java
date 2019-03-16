package controller;

import java.util.ArrayList;
import java.util.List;

public class MainControllerObserverImpl implements MainControllerObserver{
	
	private MainView mainView;
	private final List<SecondaryController> secondaryControllers;
	
	public MainControllerObserverImpl() {
		this.secondaryControllers = new ArrayList<>();
		mainView = new MainViewImpl();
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

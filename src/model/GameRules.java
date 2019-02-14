package model;

import java.util.Map;

import model.objects.GameObject;
import util.Coordinates;

public interface GameRules {
	public Map<Coordinates, Cell> getInitialMap();
}

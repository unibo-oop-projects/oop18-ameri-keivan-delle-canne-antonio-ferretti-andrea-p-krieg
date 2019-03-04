package model;

import model.map.Case;
import model.objects.terrains.Terrain;

public interface CaseFactory {
    Case getEmptyCase(Terrain caseTerrain);
}

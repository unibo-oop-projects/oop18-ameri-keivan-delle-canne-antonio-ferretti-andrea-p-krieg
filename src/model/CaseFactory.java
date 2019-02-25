package model;

import model.map.Case;
import model.objects.Terrain;

public interface CaseFactory {
    Case getEmptyCase(Terrain caseTerrain);
}

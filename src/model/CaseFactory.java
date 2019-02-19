package model;

import model.objects.Terrain;

public interface CaseFactory {
    Case getEmptyCase(Terrain caseTerrain);
}

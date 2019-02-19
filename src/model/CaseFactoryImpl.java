package model;

import model.objects.Terrain;

//maybe do with flyweight (cache)
public class CaseFactoryImpl implements CaseFactory {

    @Override
    public Case getEmptyCase(final Terrain caseTerrain) {
        return new CaseImpl(caseTerrain);
    }

}

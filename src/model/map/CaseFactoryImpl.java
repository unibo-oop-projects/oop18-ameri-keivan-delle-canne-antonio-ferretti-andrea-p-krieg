package model.map;

import model.objects.terrains.Terrain;

//maybe do with flyweight (cache)
/**
 *package protected.
 */
class CaseFactoryImpl implements CaseFactory {

    /**{@inheritDoc}**/@Override
    public Case getEmptyCase(final Terrain caseTerrain) {
        return new CaseImpl(caseTerrain);
    }

}

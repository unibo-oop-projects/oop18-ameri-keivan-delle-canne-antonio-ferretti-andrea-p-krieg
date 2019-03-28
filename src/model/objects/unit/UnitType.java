package model.objects.unit;

/**
 * enum dove sono racchiusi i tipi di unità possibili.
 *
 */
public enum UnitType {
    /**
     * unità di piccole dimensioni che colpiscono solo nemici a distanza 1.
     */
    BasicCloseFighter,
    /**
     * unità di taglia maggiore che colpiscono solo nemici a distanza 1.
     */
    CloseFighter,
    /**
     * unità con gittata media.
     */
    BasicDistanceFighter,
    /**
     * unità con gittata elevata.
     */
    DistanceFighter,
    /**
     * unità eroe fisica.
     */
    CloseHero,
    /**
     * unità eroe che combatte da lontano.
     */
    DistanceHero;
}

package model.objects.unit;

/**
 * enum dove sono racchiusi i tipi di unità possibili.
 *
 */
public enum UnitType {
	/**
	 * LowDistanceBasic è per indicare le unità di piccole dimensioni che colpiscono solo nemici a distanza 1.
	 */
	lowDistanceBasic,
	/**
	 * LowDistance è per indicare unità di taglia maggiore che colpiscono solo nemici a distanza 1.
	 */
	lowDistance,
	/**
	 * MidDistance è per indicere unità con gittata media.
	 */
	midDistance,
	/**
	 * HighDistance è per indicare unità con gittata elevata.
	 */
	highDistance,
	/**
	 * Hero è l'unità eroe.
	 */
	Hero
}

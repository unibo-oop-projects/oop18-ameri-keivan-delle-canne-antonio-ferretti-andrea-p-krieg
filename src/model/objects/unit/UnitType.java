package model.objects.unit;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * enum dove sono racchiusi i tipi di unità possibili.
 *
 */
public enum UnitType {
    /**
     * LowDistanceBasic è per indicare le unità di piccole dimensioni che colpiscono
     * solo nemici a distanza 1.
     */
    lowDistanceBasic,
    /**
     * LowDistance è per indicare unità di taglia maggiore che colpiscono solo
     * nemici a distanza 1.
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
    Hero;

//    /**
//     *  LowDistanceBasic data.
//     */
//    private static final int LOW_BASIC_STRENGTH = 20;
//    private static final int LOW_BASIC_HP = 20;
//    private static final int LOW_BASIC_MOV_RANGE = 1;
//    private static final int LOW_BASIC_ATT_RANGE = 1;
//    private static final int LOW_BASIC_POSSIBLE_MOV = 1;
//    private static final int LOW_BASIC_POSSIBLE_ATT = 1;
//    
//    /**
//     *  LowDistance data.
//     */
//    private static final int LOW_STRENGTH = 30;
//    private static final int LOW_HP = 30;
//    private static final int LOW_MOV_RANGE = 3;
//    private static final int LOW_ATT_RANGE = 1;
//    private static final int LOW_POSSIBLE_MOV = 1;
//    private static final int LOW_POSSIBLE_ATT = 1;  
//    
//    /**
//     *  MidDistance data.
//     */
//    private static final int MID_STRENGTH = 10;
//    private static final int MID_HP = 15;
//    private static final int MID_MOV_RANGE = 1;
//    private static final int MID_ATT_RANGE = 3;
//    private static final int MID_POSSIBLE_MOV = 1;
//    private static final int MID_POSSIBLE_ATT = 1; 
//    
//    /**
//     *  HighDistance data.
//     */
//    private static final int HIGH_STRENGTH = 10;
//    private static final int HIGH_HP = 15;
//    private static final int HIGH_MOV_RANGE = 2;
//    private static final int HIGH_ATT_RANGE = 5;
//    private static final int HIGH_POSSIBLE_MOV = 1;
//    private static final int HIGH_POSSIBLE_ATT = 1;
//
//    private final Map<UnitType, List<Integer>> unitData = new HashMap<>();
//
//    /**
//     * order: STR, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_MOV, POSSIBLE_ATT.
//     * @return map of unit's data for each UnitType.
//     */
//    public Map<UnitType, List<Integer>> getUnitData() {
//        unitData.put(UnitType.lowDistanceBasic, Arrays.asList(LOW_BASIC_STRENGTH, LOW_BASIC_HP, LOW_BASIC_MOV_RANGE,
//                LOW_BASIC_ATT_RANGE, LOW_BASIC_POSSIBLE_MOV, LOW_BASIC_POSSIBLE_ATT));
//        unitData.put(UnitType.lowDistance, Arrays.asList(LOW_STRENGTH, LOW_HP, LOW_MOV_RANGE,
//                LOW_ATT_RANGE, LOW_POSSIBLE_MOV, LOW_POSSIBLE_ATT));
//        unitData.put(UnitType.midDistance, Arrays.asList(MID_STRENGTH, MID_HP, MID_MOV_RANGE,
//                MID_ATT_RANGE, MID_POSSIBLE_MOV, MID_POSSIBLE_ATT));
//        unitData.put(UnitType.highDistance, Arrays.asList(HIGH_STRENGTH, HIGH_HP, HIGH_MOV_RANGE,
//                HIGH_ATT_RANGE, HIGH_POSSIBLE_MOV, HIGH_POSSIBLE_ATT));
//        return unitData;
//    }
}

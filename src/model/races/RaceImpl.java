package model.races;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.objects.unit.UnitType;

/**
 * Classe generica per le razze.
 */
public class RaceImpl implements Race {

//FORSE LA CLASSE VA FATTA ASTRATTA CON IL METODO getBoost().
    private static final int STR_INDEX = 0;
    private static final int HP_INDEX = 1;
    private static final int MOV_RANGE_INDEX = 2;
    private static final int ATT_RANGE_INDEX = 3;
    private static final int POSSIBLE_MOV_INDEX = 4;
    private static final int POSSIBLE_ATT_INDEX = 5;
    private final String name;
    private final Map<UnitType, List<Optional<Integer>>> boostMap;

    /**
     * La mappa dei boost associa ad ogni tipo di unità dei caratteristici boost
     * della razza. L'ordine dei boost nella lista è: 
     * (StrBoost, HpBoost, MovRangeBoost, AttRangeBoost, PossibleMovBoost, PossibleAttBoost)
     * 
     * @param name race name.
     * @param boostMap mappa dei boost.
     */
    public RaceImpl(final String name, final Map<UnitType, List<Optional<Integer>>> boostMap) {
        this.name = name;
        this.boostMap = boostMap;
    }

    @Override
    public String getRaceName() {
        return this.name;
    }

    private int getBoost(final UnitType unitType, final int index) {
        return boostMap.get(unitType).get(index).isPresent() ? boostMap.get(unitType).get(index).get() : 0;
    }

    @Override
    public int getStrBoost(final UnitType unitType) {
        return getBoost(unitType, STR_INDEX);
    }

    @Override
    public int getHpBoost(final UnitType unitType) {
        return getBoost(unitType, HP_INDEX);
    }

    @Override
    public int getMovRangeBoost(final UnitType unitType) {
        return getBoost(unitType, MOV_RANGE_INDEX);
    }

    @Override
    public int getAttRangeBoost(final UnitType unitType) {
        return getBoost(unitType, ATT_RANGE_INDEX);
    }

    @Override
    public int getPossibleMovBoost(final UnitType unitType) {
        return getBoost(unitType, POSSIBLE_MOV_INDEX);
    }

    @Override
    public int getPossibleAttBoost(final UnitType unitType) {
        return getBoost(unitType, POSSIBLE_ATT_INDEX);
    }

}

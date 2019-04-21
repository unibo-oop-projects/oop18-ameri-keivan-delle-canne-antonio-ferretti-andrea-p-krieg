package model.races;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.Cost;
import model.objects.unit.UnitType;

/**
 * Classe generica per le razze. TODO aggiungere boost per la creazione e non
 * per lo sblocco.
 */
public abstract class RaceImpl implements Race {

//FORSE LA CLASSE VA FATTA ASTRATTA CON IL METODO getBoost().
    private static final int STR_INDEX = 0;
    private static final int HP_INDEX = 1;
    private static final int MOV_RANGE_INDEX = 2;
    private static final int ATT_RANGE_INDEX = 3;
    private static final int POSSIBLE_ATT_INDEX = 4;

    private final Map<UnitType, List<Optional<Integer>>> unitStatsBoost;
    private final Map<UnitType, Cost> unitCostBoost;
    private final String name;

    /**
     * La mappa dei boost associa ad ogni tipo di unità dei caratteristici boost
     * della razza. L'ordine dei boost nella lista è: (StrBoost, HpBoost,
     * MovRangeBoost, AttRangeBoost, PossibleMovBoost, PossibleAttBoost)
     * 
     * @param name     race name.
     * @param unitStatsBoost mappa dei boost.
     * @param unitCostBoost 
     */
    public RaceImpl(final String name, final Map<UnitType, List<Optional<Integer>>> unitStatsBoost,
            final Map<UnitType, Cost> unitCostBoost) {
        this.name = name;
        this.unitStatsBoost = unitStatsBoost;
        this.unitCostBoost = unitCostBoost;
    }

    /** {@inheritDoc} **/
    @Override
    public String getRaceName() {
        return this.name;
    }

    private int getBoost(final UnitType unitType, final int index) {
        return unitStatsBoost.get(unitType).get(index).isPresent() ? unitStatsBoost.get(unitType).get(index).get() : 0;
    }

    /** {@inheritDoc} **/
    @Override
    public int getStrBoost(final UnitType unitType) {
        return getBoost(unitType, STR_INDEX);
    }

    /** {@inheritDoc} **/
    @Override
    public int getHpBoost(final UnitType unitType) {
        return getBoost(unitType, HP_INDEX);
    }

    /** {@inheritDoc} **/
    @Override
    public int getMovRangeBoost(final UnitType unitType) {
        return getBoost(unitType, MOV_RANGE_INDEX);
    }

    /** {@inheritDoc} **/
    @Override
    public int getAttRangeBoost(final UnitType unitType) {
        return getBoost(unitType, ATT_RANGE_INDEX);
    }

    /** {@inheritDoc} **/
    @Override
    public int getPossibleAttBoost(final UnitType unitType) {
        return getBoost(unitType, POSSIBLE_ATT_INDEX);
    }

    /** {@inheritDoc} **/
    @Override
    public Cost getCost(final UnitType unitType) {
        return unitCostBoost.get(unitType);
    }

}

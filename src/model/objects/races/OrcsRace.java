package model.objects.races;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.objects.unit.UnitType;
import model.player.Player;

/**
 * Orcs race.
 * 
 */
public class OrcsRace implements Race {

	private static final int STR_INDEX = 0;
	private static final int HP_INDEX = 1;
	private static final int MOV_RANGE_INDEX = 2;
	private static final int ATT_RANGE_INDEX = 3;
	private static final int POSSIBLE_MOV_INDEX = 4;
	private static final int POSSIBLE_ATT_INDEX = 5;
	private static final int LOW_DISTANCE_BASIC_ATT = 5;
	private static final int LOW_DISTANCE_HP = 10;
	private static final int MID_DISTANCE_STR = -2;
	private static final int MID_DISTANCE_HP = -3;
	private static final int MID_DISTANCE_MOV_RANGE = 1;
	private static final int MID_DISTANCE_ATT_RANGE = 1;
	private final String name;
	private final Player player;
	private final Map<UnitType, List<Optional<Integer>>> boostMap;

	/**
	 * Orcs race constructor.
	 * 
	 * La mappa dei boost associa ad ogni tipo di unità dei caratteristici boost
	 * della razza. L'ordine dei boost nella lista è: (StrBoost, HpBoost,
	 * MovRangeBoost, AttRangeBoost, PossibleMov, PossibleAtt)
	 * 
	 * @param player who choose this race.
	 */
	public OrcsRace(final Player player) {
		this.name = "Orcs";
		this.player = player;
		this.boostMap = new HashMap<>();
		this.boostMap.put(UnitType.lowDistanceBasic, Arrays.asList(Optional.of(LOW_DISTANCE_BASIC_ATT), Optional.empty(),
				Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		this.boostMap.put(UnitType.lowDistance, Arrays.asList(Optional.empty(), Optional.of(LOW_DISTANCE_HP),
				Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		this.boostMap.put(UnitType.midDistance, Arrays.asList(Optional.of(MID_DISTANCE_STR), Optional.of(MID_DISTANCE_HP),
				Optional.of(MID_DISTANCE_MOV_RANGE), Optional.of(MID_DISTANCE_ATT_RANGE), Optional.empty(), Optional.empty()));
		/* DA AGGIUNGERE ANCHE GLI ALTRI */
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

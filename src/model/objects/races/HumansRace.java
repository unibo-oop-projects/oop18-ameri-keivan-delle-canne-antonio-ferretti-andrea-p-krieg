package model.objects.races;

import model.objects.unit.SoldierUnit;
import model.objects.unit.Unit;
import model.player.Player;

/** -
 * human race.
 * 
 */
public class HumansRace implements Race {
	
	private final String name;
	private final Player player;

	/**
	 * Humans race constructor.
	 * 
	 * @param player who chose this race.
	 */
	public HumansRace(final Player player) {
		this.name = "Humans";
		this.player = player;
	}
	
	@Override
	public String getRaceName() {
		return this.name;
	}

	@Override
	public Unit createUnit(final int level) {
		switch (level) {
		case 1:
		        //TODO update
			//return new SoldierUnit(player, "Soldier", 10, 15, 1, 1, true);
		case 2:
			//return new SoldierUnit(player, "Archer", 5, 10, 1, 4, false);
		default:
			throw new IllegalArgumentException();
		}
	}

}

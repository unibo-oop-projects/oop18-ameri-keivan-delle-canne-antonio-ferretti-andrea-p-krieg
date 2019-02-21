package model.objects.races;

import model.objects.unit.SoldierUnit;
import model.objects.unit.Unit;
import model.player.Player;

/**
 * Orc race.
 * 
 * @author ameri
 *
 */
public class OrcsRace implements Race {

	private final String name;
	private final Player player;

	/**
	 * Orcs race constructor.
	 * 
	 * @param player who chose this race.
	 */
	public OrcsRace(final Player player) {
		this.name = "Orcs";
		this.player = player;
	}
	
	@Override
	public String getRaceName() {
		return this.name;
	}

	@Override
	public Unit createUnit(int level) {

		switch(level) {
			case 1:
			    //TODO update
				//return new SoldierUnit(player, "Soldier", 10, 15, 1, 1, true);
			case 2:
				//return new SoldierUnit(player, "Goblin", 5, 10, 1, 3, true);
			default:
				throw new IllegalArgumentException();
		}
	}

}

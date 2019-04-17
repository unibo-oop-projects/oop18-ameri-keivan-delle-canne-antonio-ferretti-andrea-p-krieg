package model.objects.structures;

import java.util.Optional;

import model.Cost;
import model.player.Player;

/**
 * IMPLEMENTAZIONE DELLA CAPITALE.
 *
 */
public class CapitalImpl extends CityImpl implements Capital {

	private final String name;
	private final double enemyAttackReduction;
	private final int populationBoost;
	private final Cost unlockCost;

	/**
	 * CapitalImpl constructor.
	 * 
	 * @param player          that own the capital;
	 * @param name            of the capital;
	 * @param defenseBoost    it is a boost to be applied to the unit that is
	 *                        defending the capital;
	 * @param populationBoost it is a boost to be applied to the population produced
	 *                        by the capital;
	 * @param unlockCost      is the cost to unlock a new capital level.
	 */
	public CapitalImpl(final Optional<Player> player, final String name, final double defenseBoost,
			final int populationBoost, final Cost unlockCost) {
		super(player);
		this.name = name;
		this.enemyAttackReduction = defenseBoost;
		this.populationBoost = populationBoost;
		this.unlockCost = unlockCost;
	}

	/** {@inheritDoc} **/
	@Override
	public double getEnemyAttackReduction() {
		return this.enemyAttackReduction;
	}

	/** {@inheritDoc} **/
	@Override
	public int getQuantity() {
		return POPULATION + populationBoost;
	}

	/** {@inheritDoc} **/
	@Override
	public String getDescription() {
		return this.name + "\nOwner: " + getOwnerName() + getExtraInfo();
	}
	
	private String getExtraInfo() {
	    return (getOwner().isPresent() ? ("\nPopulation: " + getQuantity() + "\nAttack reduction: "
                + (100 - getEnemyAttackReduction()*100) + "%") : "");
	}

	/** {@inheritDoc} **/
	@Override
	public Cost getUnlockCost() {
		return this.unlockCost;
	}

	/** {@inheritDoc} **/
	@Override
	public String getUnlockCostToString() {
		return this.unlockCost.toString();
	}

}

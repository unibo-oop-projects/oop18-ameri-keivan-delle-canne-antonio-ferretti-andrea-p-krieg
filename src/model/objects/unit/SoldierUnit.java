package model.objects.unit;

import java.util.Optional;
import java.util.Set;

import model.objects.Ability;
import model.objects.unit.Unit;
import model.player.Player;

/**
 * Terrain normal unit
 * 
 * @author ameri
 *
 */
public class SoldierUnit implements Unit {


	private Optional<Player> owner;
	private final String name;
	private final int strength;
	private final int initialLife;
	private int life;
	private final int movementRange;
	private final int attackRange;
	private boolean isMoved;
	private boolean hasAttack;
	private final boolean moveOnKill;
	
	//COSTRUTTORE SOLO PER PROVA!!!
	public SoldierUnit(final String name, final int strength, final int initialLife, final int movementRange, final int attackRange,  final boolean moveOnKill) {
		this.owner = Optional.empty();
		this.name = name;
		this.strength = strength;
		this.initialLife = initialLife;
		this.life = initialLife;
		this.movementRange = movementRange;
		this.attackRange = attackRange;
		this.isMoved = false;
		this.hasAttack = false;
		this.moveOnKill = moveOnKill;
	}
	
	public SoldierUnit(final Player player, final String name, final int strength, final int initialLife, final int movementRange, final int attackRange,  final boolean moveOnKill) {
		this.owner = Optional.of(player);
		this.name = name;
		this.strength = strength;
		this.initialLife = initialLife;
		this.life = initialLife;
		this.movementRange = movementRange;
		this.attackRange = attackRange;
		this.isMoved = false;
		this.hasAttack = false;
		this.moveOnKill = moveOnKill;
	}
	
	@Override
	public String getName() {
		return this.name;
	}
	
//	@Override
//	public void setStrength(int strength) {
//		
//	}

	@Override
	public int getStrength() {
		return this.strength;
	}

	@Override
	public void setLife(final int life) {
		this.life = life;
	}

	@Override
	public int getLife() {
		return this.life;
	}
	
	@Override
	public int getInitialLife() {
		return this.initialLife;
	}

	@Override
	public int getAttackRange() {
		return this.attackRange;
	}

	@Override
	public int getMovementRange() {
		return this.movementRange;
	}

	@Override
	public void setMovement(final boolean isMoved) {
		this.isMoved = isMoved;
	}

	@Override
	public boolean isMoved() {
		return this.isMoved;
	}

	@Override
	public void setAttack(final boolean hasAttacked) {
		this.hasAttack = hasAttacked;
	}

	@Override
	public boolean hasAttacked() {
		return this.hasAttack;
	}

	@Override
	public boolean moveOnKill() {
		return this.moveOnKill;
	}

	@Override
	public Optional<Player> getOwner() {
		return this.owner;
	}

	@Override
	public void setOwner(Player player) {
		this.owner = Optional.of(player);
	}

	@Override
	public void removeOwner() {
		this.owner = Optional.empty();
	}

	@Override
	public boolean isDead() {
		// TODO Auto-generated method stub
		return this.life == 0;
	}

	@Override
	public void takeDamage(int opponentsStrength) {
		// TODO Auto-generated method stub
		if(this.life < opponentsStrength) {
			this.life = 0;
		} else {
			this.life -= opponentsStrength;
		}
	}

	@Override
	public void move() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void attack() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void reset() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Set<Ability> getAbilities() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void addAbility(Ability ability) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removeAbility(Ability ability) {
		// TODO Auto-generated method stub
		
	}

}

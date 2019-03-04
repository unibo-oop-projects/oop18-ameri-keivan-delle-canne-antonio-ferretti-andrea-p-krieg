package model.objects.unit;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.objects.abilities.Ability;
import model.player.Player;

/**
 * 
 * classe astratta che viene usata per gestire le unità.
 *
 */
public class UnitImpl implements Unit {

    private Optional<Player> owner;
    private final String name;
    private final int strength;
    private final int initialHp;
    private int hp;
    private final int moveRange;
    private final int attackRange;
    private final int possibleMove;
    private final int possibleAttack;
    private int moveCount;
    private int attackCount;
    private final boolean moveOnKill;
    private final Set<Ability> abilities;

    /**
     * UnitImpl constructor.
     * 
     * @param owner          unit's owner.
     * @param name           unit's name.
     * @param strength       unit's strength.
     * @param initialHp      unit's initial life.
     * @param moveRange      unit's movement range.
     * @param attackRange    unit's attack range.
     * @param possibleMove   unit's possible movement in a turn.
     * @param possibleAttack unit's possible attack in a turn.
     * @param moveOnKill     if the unit kills the opponent, he moves in the
     *                       opponent's cell.
     */
    public UnitImpl(final Optional<Player> owner, final String name, final int strength, final int initialHp,
            final int moveRange, final int attackRange, final int possibleMove, final int possibleAttack,
            final boolean moveOnKill) {
        this.owner = owner;
        this.name = name;
        this.strength = strength;
        this.initialHp = initialHp;
        this.hp = initialHp;
        this.moveRange = moveRange;
        this.attackRange = attackRange;
        this.possibleMove = possibleMove;
        this.possibleAttack = possibleAttack;
        this.moveCount = 0;
        this.attackCount = 0;
        this.moveOnKill = moveOnKill;
        this.abilities = new HashSet<>();
        this.owner.get().addUnit(this);
    }

    @Override
    public Optional<Player> getOwner() {
        return this.owner;
    }

    // NON SERVE PER ORA
    @Override
    public void setOwner(final Player player) {
        this.owner = Optional.of(player);
    }

    // NON SERVE PER ORA
    @Override
    public void removeOwner() {
        this.owner = Optional.empty();
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getStrength() {
        return this.strength;
    }

    @Override
    public void setHp(final int hp) {
        this.hp = hp;
    }

    @Override
    public int getHp() {
        return this.hp;
    }

    @Override
    public int getInitialHp() {
        return this.initialHp;
    }

    @Override
    public boolean isDead() {
        return this.hp == 0;
    }

    @Override
    public int getAttackRange() {
        return this.attackRange;
    }

    @Override
    public int getMovementRange() {
        return this.moveRange;
    }

    @Override
    public void move() {
        if (canMove()) {
            this.moveCount++;
        }
    }

    @Override
    public boolean canMove() {
        return possibleMove > moveCount;
    }

    @Override
    public void attack() {
        if (canAttack()) {
            this.attackCount++;
        }
    }

    @Override
    public boolean canAttack() {
        return possibleAttack > attackCount;
    }

    @Override
    public boolean moveOnKill() {
        return this.moveOnKill;
    }

    @Override
    public void takeDamage(final int opponentsStrength) {
        if (this.hp < opponentsStrength) {
            hp = 0;
        }
        hp -= opponentsStrength;
    }

    @Override
    public void reset() {
        this.moveCount = 0;
        this.attackCount = 0;
    }

    @Override
    public String getInfo() {
        return this.name + "\nStrength: " + this.strength + "\nHp: " + this.hp + "/" + this.initialHp
                + "\nRemaining Movements: " + (this.possibleMove - this.moveCount) + "\nRemainig Attacks: "
                + (this.possibleAttack - this.attackCount);
    }

    @Override
    public Set<Ability> getAbilities() {
        return this.abilities;
    }

    @Override
    public void addAbility(final Ability ability) {
        if (!abilities.contains(ability)) {
            this.abilities.add(ability);
        }
    }

    @Override
    public void removeAbility(final Ability ability) {
        if (abilities.contains(ability)) {
            this.abilities.remove(ability);
        }
    }

}

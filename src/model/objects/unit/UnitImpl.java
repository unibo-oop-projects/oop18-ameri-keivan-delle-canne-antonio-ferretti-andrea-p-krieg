package model.objects.unit;

import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import model.objects.AbstractGameObject;
import model.objects.abilities.Ability;
import model.objects.abilities.WalkOnLandAbility;
import model.player.Player;
import model.resources.Resource;

/**
 * 
 * classe che viene usata per gestire le unità.
 *
 */
public class UnitImpl extends AbstractGameObject implements Unit {

    private static final String FREE = "Free";
    private final String name;
    private final int strength;
    private final int initialHp;
    private int hp;
    private final int movementRange;
    private final int attackRange;
    private final int possibleMove;
    private final int possibleAttack;
    private int moveCount;
    private int attackCount;
    private final boolean moveOnKill;
    private final Set<Ability> abilities;
    private final Optional<Map<Resource, Integer>> unitCost;
    private final Optional<Map<Resource, Integer>> unitUnlockCost;

    /**
     * UnitImpl constructor.
     * 
     * @param owner          unit's owner.
     * @param name           unit's name.
     * @param strength       unit's strength.
     * @param initialHp      unit's initial life.
     * @param movementRange      unit's movement range.
     * @param attackRange    unit's attack range.
     * @param possibleMove   unit's possible movement in a turn.
     * @param possibleAttack unit's possible attack in a turn.
     * @param unitCost       unit's cost.
     * @param unitUnlockCost unit's unlock cost.
     * @param moveOnKill     if the unit kills the opponent, he moves in the
     *                       opponent's cell.
     */
    public UnitImpl(final Player owner, final String name, final int strength, final int initialHp,
            final int movementRange, final int attackRange, final int possibleMove, final int possibleAttack,
            final boolean moveOnKill, final Optional<Map<Resource, Integer>> unitCost,
            final Optional<Map<Resource, Integer>> unitUnlockCost) {
        setOwner(owner);
        this.name = name;
        this.strength = strength;
        this.initialHp = initialHp;
        this.hp = initialHp;
        this.movementRange = movementRange;
        this.attackRange = attackRange;
        this.possibleMove = possibleMove;
        this.possibleAttack = possibleAttack;
        this.moveCount = 0;
        this.attackCount = 0;
        this.moveOnKill = moveOnKill;
        this.abilities = new HashSet<>();
        this.unitCost = unitCost;
        this.unitUnlockCost = unitUnlockCost;
        this.abilities.add(WalkOnLandAbility.getWalkOnLandAbility());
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
        return this.hp <= 0;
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
    public boolean movesAfterKill() {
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

    @Override
    public String getDescription() {
        return this.name + "\nStrength: " + this.strength + "\nHp: " + this.hp + "/" + this.initialHp
                + "\nMovement Range: " + (this.movementRange) + "\nAttack Range: " + (this.attackRange)
                + "\nRemaining Movements: " + (this.possibleMove - this.moveCount) + "\nRemainig Attacks: "
                + (this.possibleAttack - this.attackCount);
    }

    @Override
    public Optional<Map<Resource, Integer>> getUnitCost() {
        return this.unitCost;
    }

    @Override
    public String getUnitCostToString() {
        return getCostToString(this.unitCost);

    }

    @Override
    public Optional<Map<Resource, Integer>> getUnlockUnitCost() {
        return this.unitUnlockCost;
    }

    @Override
    public String getUnitUnlockCostToString() {
        return getCostToString(this.unitUnlockCost);
    }

    private String getCostToString(final Optional<Map<Resource, Integer>> map) {
        if(!map.isPresent()) {
            return FREE;
        } else {
            String result = "";
            boolean first = true;
            for (Entry<Resource, Integer> e : map.get().entrySet().stream()
                    .sorted((e1, e2) -> e1.getKey().getName().compareTo(e2.getKey().getName()))
                    .collect(Collectors.toList())) {
                if (first) {
                    result += (e.getValue() + " " + e.getKey().getName());
                    first = false;
                } else {
                    result += (", " + e.getValue() + " " + e.getKey().getName());
                }
            }
            return result;
        }
    }
}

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
 * SCRIVER DI COME FUNZIONA IL MOVIEMENTO ovvero il primo movimento e
 * eventualmente quello dopo l'attacco. dire che il primo movimento nel
 * costruttore è settato a true perchè inizialmente non si deve muovere.
 * 
 * Spiegare come funziona move() nella documentazione
 * 
 * e dire che quando si muove dopo l'attacco se potesse non può più attaccare
 * 
 * il primo movimento lo fa solo se non ha ancora attaccato.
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
    private final int possibleAttack;
    private int attackCount;
    private boolean didFirstMovement;
    private boolean movedAfterAttack;
    private final boolean canMoveAfterAttack;
    private final boolean moveOnKill;
    private final Set<Ability> abilities;
    private final Optional<Map<Resource, Integer>> unitCost;
    private final Optional<Map<Resource, Integer>> unitUnlockCost;

    /**
     * UnitImpl constructor.
     * 
     * @param owner              unit's owner.
     * @param name               unit's name.
     * @param strength           unit's strength.
     * @param initialHp          unit's initial life.
     * @param movementRange      unit's movement range.
     * @param attackRange        unit's attack range.
     * @param possibleAttack     unit's possible attack in a turn.
     * @param canMoveAfterAttack if the unit can move after he has attacked someone.
     * @param moveOnKill         if the unit kills the opponent, he moves in the
     *                           opponent's cell.
     * @param unitCost           unit's cost.
     * @param unitUnlockCost     unit's unlock cost.
     */
    public UnitImpl(final Player owner, final String name, final int strength, final int initialHp,
            final int movementRange, final int attackRange, final int possibleAttack, final boolean canMoveAfterAttack,
            final boolean moveOnKill, final Optional<Map<Resource, Integer>> unitCost,
            final Optional<Map<Resource, Integer>> unitUnlockCost) {
        setOwner(owner);
        this.name = name;
        this.strength = strength;
        this.initialHp = initialHp;
        this.hp = initialHp;
        this.movementRange = movementRange;
        this.attackRange = attackRange;
        this.possibleAttack = possibleAttack;
        this.canMoveAfterAttack = canMoveAfterAttack;
        this.moveOnKill = moveOnKill;
        this.unitCost = unitCost;
        this.unitUnlockCost = unitUnlockCost;
        this.movedAfterAttack = true;
        this.didFirstMovement = true;
        this.attackCount = possibleAttack;
        this.abilities = new HashSet<>();
        this.abilities.add(WalkOnLandAbility.getWalkOnLandAbility());
    }

    /**{@inheritDoc}**/@Override
    public String getName() {
        return this.name;
    }

    /**{@inheritDoc}**/@Override
    public int getStrength() {
        return this.strength;
    }

    /**{@inheritDoc}**/@Override
    public void setHp(final int hp) {
        this.hp = hp;
    }

    /**{@inheritDoc}**/@Override
    public int getHp() {
        return this.hp;
    }

    /**{@inheritDoc}**/@Override
    public int getInitialHp() {
        return this.initialHp;
    }

    /**{@inheritDoc}**/@Override
    public boolean isDead() {
        return this.hp <= 0;
    }

    /**{@inheritDoc}**/@Override
    public int getAttackRange() {
        return this.attackRange;
    }

    /**{@inheritDoc}**/@Override
    public int getMovementRange() {
        return this.movementRange;
    }

    /**{@inheritDoc}**/@Override
    public void move() {
        if (canMove()) {
            if (!this.didFirstMovement) {
                this.didFirstMovement = true;
            } else if (this.canMoveAfterAttack){
                this.movedAfterAttack = true;
                this.attackCount = this.possibleAttack;
            }
        }
    }

    /**{@inheritDoc}**/@Override
    public boolean canMove() {
        return (!this.didFirstMovement && this.attackCount == 0) || (this.canMoveAfterAttack && !this.movedAfterAttack);
    }

    /**{@inheritDoc}**/@Override
    public void attack() {
        if (canAttack()) {
            this.attackCount++;
            if (this.canMoveAfterAttack) {
                this.movedAfterAttack = false;
            }
        }
    }

    /**{@inheritDoc}**/@Override
    public boolean canAttack() {
        return possibleAttack > attackCount;
    }

    /**{@inheritDoc}**/@Override
    public boolean movesAfterKill() {
        return this.moveOnKill;
    }

    /**{@inheritDoc}**/@Override
    public void takeDamage(final int opponentsStrength) {
        if (this.hp < opponentsStrength) {
            hp = 0;
        }
        hp -= opponentsStrength;
    }

    /**{@inheritDoc}**/@Override
    public void reset() {
        this.didFirstMovement = false;
        if (this.canMoveAfterAttack) {
            this.movedAfterAttack = true;
        }
        this.attackCount = 0;
    }

    /**{@inheritDoc}**/@Override
    public Set<Ability> getAbilities() {
        return this.abilities;
    }

    /**{@inheritDoc}**/@Override
    public void addAbility(final Ability ability) {
        if (!abilities.contains(ability)) {
            this.abilities.add(ability);
        }
    }

    /**{@inheritDoc}**/@Override
    public void removeAbility(final Ability ability) {
        if (abilities.contains(ability)) {
            this.abilities.remove(ability);
        }
    }

    /**{@inheritDoc}**/@Override
    public String getDescription() {
        return this.name + "\nStrength: " + this.strength + "\nHp: " + this.hp + "/" + this.initialHp
                + "\nMovement Range: " + this.movementRange + "\nAttack Range: " + (this.attackRange)
                + "\nRemainig Attacks: " + (this.possibleAttack - this.attackCount) + "\nCan move: " + canMove()
                + "\nCan move after attacking: " + this.canMoveAfterAttack + "\nMove on kill: " + this.moveOnKill;
    }

    /**{@inheritDoc}**/@Override
    public Optional<Map<Resource, Integer>> getUnitCost() {
        return this.unitCost;
    }

    /**{@inheritDoc}**/@Override
    public String getUnitCostToString() {
        return getCostToString(this.unitCost);

    }

    /**{@inheritDoc}**/@Override
    public Optional<Map<Resource, Integer>> getUnlockUnitCost() {
        return this.unitUnlockCost;
    }

    /**{@inheritDoc}**/@Override
    public String getUnitUnlockCostToString() {
        return getCostToString(this.unitUnlockCost);
    }

    private String getCostToString(final Optional<Map<Resource, Integer>> map) {
        if (!map.isPresent()) {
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

package model.objects;

import java.util.List;
import java.util.Optional;

import model.player.Player;

public final class BasicPg extends AbstractPg {

    public BasicPg() {
    }

    @Override
    public boolean canAttack() {
        return canMove();
    }

    @Override
    public boolean canMove() {
        return true;
    }

    @Override
    public void takeDamage(final int damage) {
        // TODO Auto-generated method stub
    }

    @Override
    public int getAttack() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public boolean isDead() {
        // TODO Auto-generated method stub
        return true;
    }

    @Override
    public boolean moveOnKill() {
        // TODO Auto-generated method stub
        return true;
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
    public boolean canAct() {
        return true;
    }

    @Override
    public int getHp() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public List<Ability> getAbilities() {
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

    @Override
    public int getAttackRange() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int getMovementRange() {
        // TODO Auto-generated method stub
        return 0;
    }

}

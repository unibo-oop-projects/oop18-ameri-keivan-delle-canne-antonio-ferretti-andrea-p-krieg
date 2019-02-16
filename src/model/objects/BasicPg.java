package model.objects;

import java.util.Optional;

import model.player.Player;

public final class BasicPg extends AbstractPg {

    public BasicPg() {
    }

    @Override
    public boolean canAttack(final int distance) {
        return canMove(distance);
    }

    @Override
    public boolean canMove(final int distance) {
        return distance == 1;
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

}

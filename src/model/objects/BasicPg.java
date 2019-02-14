package model.objects;

import model.objects.GameObject.Id;

public final class BasicPg extends AbstractPg {

    public BasicPg() {
    }

    @Override
    public boolean isInAttackRange(int distance) {
        return isInMovementRange(distance);
    }

    @Override
    public boolean isInMovementRange(int distance) {
        return distance == 1;
    }

    @Override
    public void takeDamage(int damage) {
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

}

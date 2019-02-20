package model.objects;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import model.player.Player;

public class Test {

    public static void main(String[] args) {
        Vehicle v = new Vehicle() {
            
            @Override
            public void setOwner(Player player) {
                // TODO Auto-generated method stub
                
            }
            
            @Override
            public void removeOwner() {
                // TODO Auto-generated method stub
                
            }
            
            @Override
            public Optional<Player> getOwner() {
                // TODO Auto-generated method stub
                return null;
            }
            
            @Override
            public void takeDamage(int damage) {
                // TODO Auto-generated method stub
                
            }
            
            @Override
            public void reset() {
                // TODO Auto-generated method stub
                
            }
            
            @Override
            public void removeAbility(Ability ability) {
                // TODO Auto-generated method stub
                
            }
            
            @Override
            public boolean moveOnKill() {
                // TODO Auto-generated method stub
                return false;
            }
            
            @Override
            public void move() {
                // TODO Auto-generated method stub
                
            }
            
            @Override
            public boolean isDead() {
                // TODO Auto-generated method stub
                return false;
            }
            
            @Override
            public int getMovementRange() {
                // TODO Auto-generated method stub
                return 0;
            }
            
            @Override
            public int getHp() {
                // TODO Auto-generated method stub
                return 0;
            }
            
            @Override
            public int getAttackRange() {
                // TODO Auto-generated method stub
                return 0;
            }
            
            @Override
            public int getAttack() {
                // TODO Auto-generated method stub
                return 0;
            }
            
            @Override
            public Set<Ability> getAbilities() {
                // TODO Auto-generated method stub
                return null;
            }
            
            @Override
            public boolean canMove() {
                // TODO Auto-generated method stub
                return false;
            }
            
            @Override
            public boolean canAttack() {
                // TODO Auto-generated method stub
                return false;
            }
            
            @Override
            public boolean canAct() {
                // TODO Auto-generated method stub
                return false;
            }
            
            @Override
            public void attack() {
                // TODO Auto-generated method stub
                
            }
            
            @Override
            public void addAbility(Ability ability) {
                // TODO Auto-generated method stub
                
            }
            
            @Override
            public Pg getRidingPg() {
                // TODO Auto-generated method stub
                return null;
            }
        };
        System.out.println(v.getClass().isAssignableFrom(Pg.class));
    }

}

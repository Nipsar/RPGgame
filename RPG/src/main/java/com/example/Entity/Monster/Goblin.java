package com.example.Entity.Monster;

import com.example.Entity.Attacker;
import com.example.Entity.Creature;
import com.example.Entity.Damage;

public class Goblin extends Creature implements Attacker {

    private Damage damage;

    public Goblin ( String name, int health, Damage damage){
        super(name, health);
        this.damage = damage;
    }

    @Override
    public void attack(Creature target) {
        int newHealth = target.getHealth() - this.damage.getDamage();
        target.setHealth(newHealth);
    }
}

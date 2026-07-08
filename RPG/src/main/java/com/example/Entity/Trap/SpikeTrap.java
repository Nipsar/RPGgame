package com.example.Entity.Trap;

import com.example.Entity.Attacker;
import com.example.Entity.Creature;
import com.example.Entity.Damage;
import com.example.Entity.NamedEntity;
import lombok.Getter;
import lombok.Setter;

public class SpikeTrap extends NamedEntity implements Attacker {

    private Damage damage;
    public SpikeTrap(String name, Damage damage) {
        super(name);
        this.damage = damage;
    }

    @Override
    public void attack(Creature target) {
        System.out.println("Ловушка срботала " + target.getName() + " получает урон " + this.damage.getDamage());
        int newHealth = target.getHealth() - this.damage.getDamage();
        target.setHealth(newHealth);
    }
}

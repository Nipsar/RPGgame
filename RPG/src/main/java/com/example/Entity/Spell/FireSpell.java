package com.example.Entity.Spell;

import com.example.Entity.Attacker;
import com.example.Entity.Creature;
import com.example.Entity.Damage;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FireSpell extends Spell {

    private Damage damage;

    public FireSpell(String name, Damage damage) {
        super(name);
        this.damage = damage;
    }


    @Override
    public void cast(Creature target, Creature caster) {
        int newHealth = target.getHealth() - damage.getDamage();
        target.setHealth(newHealth);
    }
}

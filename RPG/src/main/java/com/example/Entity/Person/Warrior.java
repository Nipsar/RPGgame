package com.example.Entity.Person;


import com.example.Entity.Attacker;
import com.example.Entity.Creature;

import com.example.Entity.Damage;
import com.example.Entity.Spell.Spell;

public class Warrior extends Creature implements Attacker {

    private Spell fireSpell;
    private Damage damage;
    public Warrior (String name, int health, Spell fireSpell, Damage damage) {
        super(name, health);
        this.fireSpell = fireSpell;
        this.damage = damage;
    }

    @Override
    public void attack(Creature target) {
        int finalDamage = this.damage.getDamage();
        System.out.println(getName() + " Наносит урон " + finalDamage + " " + target.getName());
        int newHealth = target.getHealth() - finalDamage;
        target.setHealth(newHealth);
    }
}

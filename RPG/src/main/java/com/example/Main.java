package com.example;


import com.example.Entity.Creature;
import com.example.Entity.Damage;
import com.example.Entity.Person.Warrior;
import com.example.Entity.Spell.Spell;
import com.example.Entity.Trap.SpikeTrap;
import com.example.Entity.Monster.Goblin;
import com.example.Entity.Spell.FireSpell;

public class Main {
    public static void main(String[] args) {

        System.out.println("Начало игры");
        Damage damageFireBall = new Damage(15);
        Damage damageSpikeTrap = new Damage(10);
        Damage damageWarrior = new Damage(5);
        Spell fireBall = new FireSpell("Огненный шар", damageFireBall);
        SpikeTrap spikeTrap = new SpikeTrap("Ловушка шипы", damageSpikeTrap);
        Creature Artem = new Warrior("Артём", 100, fireBall, damageWarrior);
        Creature goblinGreen = new Goblin("Зелённый гоблин", 20, damageWarrior);



    }
}
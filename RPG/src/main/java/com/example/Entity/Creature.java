package com.example.Entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Creature extends NamedEntity{
    private int health;

    public Creature( String name, int health ) {
        super(name);
        this.health = health;
    }

}

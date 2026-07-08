package com.example.Entity.Spell;

import com.example.Entity.Creature;
import com.example.Entity.NamedEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Spell extends NamedEntity {

    public Spell(String name) {
        super(name);
    }

    public abstract void cast(Creature target, Creature caster);

}

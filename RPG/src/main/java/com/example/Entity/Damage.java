package com.example.Entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Damage {
    private int damage;

    public Damage(int damage){
        this.damage = damage;
    }
}

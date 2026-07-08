package com.example.Entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class NamedEntity {
    private String name;

    public NamedEntity(String name ){
        this.name = name;
    }
}

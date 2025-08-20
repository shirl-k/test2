package com.example.test2.domain.item;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;

@Entity
@Getter
@DiscriminatorValue("WallPaper")
public class WallPaper extends Item {

    private String styleA;
    private String styleB;
    private String styleC;

    private String color;
    private String texture;
}

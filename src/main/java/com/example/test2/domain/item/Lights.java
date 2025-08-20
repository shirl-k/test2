package com.example.test2.domain.item;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;

@Entity
@Getter
@DiscriminatorValue("Lights")
public class Lights extends Item {

    private String styleA;
    private String styleB;
    private String styleC;
}

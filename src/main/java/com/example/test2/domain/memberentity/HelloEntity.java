package com.example.test2.domain.memberentity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class HelloEntity {

    @Id @GeneratedValue
    @Column(name = "hello_id")
    private Long id;

    @Column(name = "hello_nickname")
    private String nickname;
}

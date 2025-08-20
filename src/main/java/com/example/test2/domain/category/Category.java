package com.example.test2.domain.category;

import com.example.test2.domain.item.Item;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString
@Table(name = "category")
public class Category {

    @Id @GeneratedValue
    private Long id;

    @OneToMany(mappedBy = "category")
    private List<CategorizedItems> categorizedItems = new ArrayList<>();

}

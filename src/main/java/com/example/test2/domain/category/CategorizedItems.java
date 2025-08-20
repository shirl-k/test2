package com.example.test2.domain.category;


import com.example.test2.domain.item.Item;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString
@Table(name = "categorizedItems")
public class CategorizedItems {

    @Id @GeneratedValue
    private Long id;

    @ManyToMany(mappedBy = "categorizedItems")
    private List<Item> items;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

}

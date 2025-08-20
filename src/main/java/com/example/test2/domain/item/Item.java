package com.example.test2.domain.item;


import com.example.test2.domain.category.CategorizedItems;
import com.example.test2.domain.category.Category;
import jakarta.persistence.*;

import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dtype")
@ToString  //
@Table(name = "item") //
public abstract class Item {

    @Id @GeneratedValue
    @Column(name = "item_id")
    private Long itemId;

    @Column(name = "item_name")
    private String itemName;

    private int price;

    private int stockQuantity;

    @Enumerated(EnumType.STRING)
    private StockQStatus stockQStatus;

//    @ManyToMany
//  @JoinColumn(name = "categoryItems_id")
//    private List<CategorizedItems> categorizedItems = new ArrayList<>();


    //==================================================//
    //    private String itemDescription;



    //==재고 자동 증감 비즈니스 로직==//
    public void addStockQuantity(int quantity) {
        this.stockQuantity += quantity;
    }
    public void removeStockQuantity(int orderQuantity) {
        if(this.stockQuantity - orderQuantity < 0) {
            throw new IllegalArgumentException("재고가 모두 소진되었습니다.");
        }
        }
}

package com.example.test2.domain.memberentity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.Order;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor //매개변수 없는 생성자
@ToString
@Table(name = "member")
public class Member {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id; //자동생성 id

    private String name;

    @Enumerated(EnumType.STRING)
    private String membership;

    @Embedded
    private String userInfo;

    private String shoppingCart;

    //회원별 주문 목록
    private List<Order> orders = new ArrayList<>(); //매핑 안하면 빨간줄

    @Embedded
    @Column(nullable = false)
    private String homeAddress;

    @Embedded
    @Column(nullable = false)
    private String delivAddress1; // 배송지 주소

    @Embedded
    private String delivAddress2;

    @Embedded
    private String delivAddress3;

    @Embedded
    private String relSocialAccount;






}

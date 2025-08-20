package com.example.test2.domain.member;

import com.example.test2.domain.Order.Order;
import com.example.test2.domain.valuetype.*;
import jakarta.persistence.*;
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

    @Id @GeneratedValue
    private Long id; //자동생성 id

    private String name;

    @Enumerated(EnumType.STRING)
    private Membership membershipGrade;

    @Embedded
    private UserInfo userInfo;

    //회원별 주문 목록
    @OneToMany(mappedBy = "member")
    private List<Order> orders = new ArrayList<>(); //매핑 안하면 빨간줄

    @Embedded
    @Column(nullable = false)
    private HomeAddress homeAddress;

    @Embedded
    @Column(nullable = false)
    private DelivAddress1 delivAddress1; // 배송지 주소

    @Embedded
    private DelivAddress2 delivAddress2;

    @Embedded
    private DelivAddress3 delivAddress3;

//=======================================//
    private String shoppingCart;

    @Embedded
    private RelSocialAccount relSocialAccount;

//    private List<RelSocialAccount> relSocialAccounts = new ArrayList<>();

//    private List<DelivAddress> delivAddresses = new ArrayList<>()

//










}

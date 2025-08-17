package com.example.test2.domain.valuetype;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
@Getter
public class DelivAddress1 {

    protected DelivAddress1() {
    } //값타입은 setter대신 매개변수 없는 생성자로 초기화 변경 불가능한 클래스

    private String city_d1;
    private String street_d1;
    private String zipcode_d1;

    public DelivAddress1(String city_d1, String street_d1, String zipcode_d1) {
        this.city_d1 = city_d1;
        this.street_d1 = street_d1;
        this.zipcode_d1 = zipcode_d1;
    }
}

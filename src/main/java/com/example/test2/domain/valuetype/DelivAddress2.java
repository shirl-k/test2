package com.example.test2.domain.valuetype;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
@Getter
public class DelivAddress2 {

    protected DelivAddress2() {
    } //값타입은 setter대신 매개변수 없는 생성자로 초기화 변경 불가능한 클래스

    private String city_d2;
    private String street_d2;
    private String zipcode_d2;

    public DelivAddress2(String city_d2, String street_d2, String zipcode_d2) {
        this.city_d2 = city_d2;
        this.street_d2 = street_d2;
        this.zipcode_d2 = zipcode_d2;
    }
}

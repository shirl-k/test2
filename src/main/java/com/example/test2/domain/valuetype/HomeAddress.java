package com.example.test2.domain.valuetype;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
@Getter
public class HomeAddress {

    protected HomeAddress() {
    } //값타입은 setter대신 매개변수 없는 생성자로 초기화 변경 불가능한 클래스

    private String city_h;
    private String street_h;
    private String zipcode_h;

    public HomeAddress(String city_h, String street_h, String zipcode_h) {
        this.city_h = city_h;
        this.street_h = street_h;
        this.zipcode_h = zipcode_h;
    }
}

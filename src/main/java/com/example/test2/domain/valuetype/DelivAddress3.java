package com.example.test2.domain.valuetype;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
@Getter
public class DelivAddress3 {

    protected DelivAddress3() {
    } //값타입은 setter대신 매개변수 없는 생성자로 초기화 변경 불가능한 클래스

    private String city_d3;
    private String street_d3;
    private String zipcode_d3;

    public DelivAddress3(String city_d3, String street_d3, String zipcode_d3) {
        this.city_d3 = city_d3;
        this.street_d3 = street_d3;
        this.zipcode_d3 = zipcode_d3;
    }
}

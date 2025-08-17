package com.example.test2.domain.valuetype;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
@Getter //@AllArgsConstructor
public class UserInfo {

    protected UserInfo() {
    }
    private String birth;
    private String gender;
    private String userId; //@Valid
    private String password; //@Valid
    private String nickname;
    private String phoneNum;
    private String email;
    private String marketingInfo;

    public UserInfo(String birth, String gender, String userId, String password, String nickname, String phoneNum, String email, String marketingInfo) {
        this.birth = birth;
        this.gender = gender;
        this.userId = userId;
        this.password = password;
        this.nickname = nickname;
        this.phoneNum = phoneNum;
        this.email = email;
        this.marketingInfo = marketingInfo;
    }
}

package com.example.test2.domain.valuetype;


import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
@Getter
public class RelSocialAccount {

    protected RelSocialAccount() {
    }

    private String kakaoAccount;
    private String googleAccount;
    private String gmailAccount;
    private String naverAccount;

    public RelSocialAccount(String kakaoAccount, String googleAccount, String gmailAccount, String naverAccount) {
        this.kakaoAccount = kakaoAccount;
        this.googleAccount = googleAccount;
        this.gmailAccount = gmailAccount;
        this.naverAccount = naverAccount;
    }
}

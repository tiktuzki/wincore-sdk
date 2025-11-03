package org.wincore.sdk.dto.data;

import java.io.Serializable;

public class BalancePayload implements Serializable {
    private String phone_number;

    public BalancePayload() {
    }

    public BalancePayload(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }
}


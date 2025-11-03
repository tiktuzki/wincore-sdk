package org.wincore.sdk.dto.data;

import java.io.Serializable;

public class PaymentPayload implements Serializable {
    private String wallet_type;
    private String phone_number;
    private String amount;
    private String fingerprint;
    private String fund_source;
    private String store_id;
    private String pos_id;
    private String order_id;

    public PaymentPayload() {
    }

    public PaymentPayload(String wallet_type, String phone_number, String amount, String fingerprint,
                          String fund_source, String store_id, String pos_id, String order_id) {
        this.wallet_type = wallet_type;
        this.phone_number = phone_number;
        this.amount = amount;
        this.fingerprint = fingerprint;
        this.fund_source = fund_source;
        this.store_id = store_id;
        this.pos_id = pos_id;
        this.order_id = order_id;
    }

    public String getWallet_type() {
        return wallet_type;
    }

    public void setWallet_type(String wallet_type) {
        this.wallet_type = wallet_type;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(String fingerprint) {
        this.fingerprint = fingerprint;
    }

    public String getFund_source() {
        return fund_source;
    }

    public void setFund_source(String fund_source) {
        this.fund_source = fund_source;
    }

    public String getStore_id() {
        return store_id;
    }

    public void setStore_id(String store_id) {
        this.store_id = store_id;
    }

    public String getPos_id() {
        return pos_id;
    }

    public void setPos_id(String pos_id) {
        this.pos_id = pos_id;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }
}


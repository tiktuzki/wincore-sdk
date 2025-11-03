package org.wincore.sdk.dto.data;

import java.io.Serializable;

public class RefundPayload implements Serializable {
    private String amount;
    private String fingerprint;
    private String trans_id;
    private String order_id;
    private String payment_order_id;

    public RefundPayload() {
    }

    public RefundPayload(String amount, String fingerprint, String trans_id, String order_id, String payment_order_id) {
        this.amount = amount;
        this.fingerprint = fingerprint;
        this.trans_id = trans_id;
        this.order_id = order_id;
        this.payment_order_id = payment_order_id;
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

    public String getTrans_id() {
        return trans_id;
    }

    public void setTrans_id(String trans_id) {
        this.trans_id = trans_id;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getPayment_order_id() {
        return payment_order_id;
    }

    public void setPayment_order_id(String payment_order_id) {
        this.payment_order_id = payment_order_id;
    }
}
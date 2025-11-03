package org.wincore.sdk.dto.data;

import java.io.Serializable;
import java.util.List;

public class ChangeFingerprintPayload implements Serializable {
    private String phone_number;
    private String code;
    private String store_id;
    private String pos_id;
    private String cashier_id;
    private List<FingerprintEnrollment> fpEnrollments;

    public ChangeFingerprintPayload() {
    }

    public ChangeFingerprintPayload(String phone_number, String code, String store_id, String pos_id,
                                    String cashier_id, List<FingerprintEnrollment> fpEnrollments) {
        this.phone_number = phone_number;
        this.code = code;
        this.store_id = store_id;
        this.pos_id = pos_id;
        this.cashier_id = cashier_id;
        this.fpEnrollments = fpEnrollments;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public String getCashier_id() {
        return cashier_id;
    }

    public void setCashier_id(String cashier_id) {
        this.cashier_id = cashier_id;
    }

    public List<FingerprintEnrollment> getFpEnrollments() {
        return fpEnrollments;
    }

    public void setFpEnrollments(List<FingerprintEnrollment> fpEnrollments) {
        this.fpEnrollments = fpEnrollments;
    }
}


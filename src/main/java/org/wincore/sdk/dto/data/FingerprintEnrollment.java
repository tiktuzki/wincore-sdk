package org.wincore.sdk.dto.data;

import java.io.Serializable;

public class FingerprintEnrollment implements Serializable {
    private String fpIndex;
    private String base64Str;

    public FingerprintEnrollment() {
    }

    public FingerprintEnrollment(String fpIndex, String base64Str) {
        this.fpIndex = fpIndex;
        this.base64Str = base64Str;
    }

    public String getFpIndex() {
        return fpIndex;
    }

    public void setFpIndex(String fpIndex) {
        this.fpIndex = fpIndex;
    }

    public String getBase64Str() {
        return base64Str;
    }

    public void setBase64Str(String base64Str) {
        this.base64Str = base64Str;
    }
}


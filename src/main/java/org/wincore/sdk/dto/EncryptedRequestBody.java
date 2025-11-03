package org.wincore.sdk.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Builder
@AllArgsConstructor
@JsonDeserialize(builder = EncryptedRequestBody.EncryptedRequestBodyBuilder.class)
public class EncryptedRequestBody implements Serializable {
    final private String merchantId;
    final private String requestId;
    final private String cipherData;
    final private String base64Iv;
    final private String signature;

//    @JsonCreator
//    public EncryptedRequestBody(String merchantId, String requestId, String cipherData, String base64Iv, String signature) {
//        this.merchantId = merchantId;
//        this.requestId = requestId;
//        this.cipherData = cipherData;
//        this.base64Iv = base64Iv;
//        this.signature = signature;
//    }

    @Override
    public String toString() {
        return "EncryptedRequestBody{" +
                "merchantId='" + merchantId + '\'' +
                ", requestId='" + requestId + '\'' +
                ", cipherData='" + cipherData + '\'' +
                ", base64Iv='" + base64Iv + '\'' +
                ", signature='" + signature + '\'' +
                '}';
    }
}

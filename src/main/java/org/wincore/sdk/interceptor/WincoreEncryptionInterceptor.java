package org.wincore.sdk.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.wincore.sdk.crypto.CryptLib;
import org.wincore.sdk.crypto.Cryption;
import org.wincore.sdk.dto.EncryptedRequestBody;
import org.wincore.sdk.dto.RequestDataWrapper;
import org.wincore.sdk.dto.WinCoreRequestBody;

import java.io.IOException;
import java.util.Base64;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Raw data before encryption:
 * * {
 * "merchant_id": "10001",
 * "request_id": "384737389",
 * "data": {
 * "action_type": "send_otp",
 * "phone_number" : "0989337468",
 * "store_id":"1001",
 * "pos_id":"101"
 * }
 * }
 * After encryption:
 * {
 * "merchant_id": "10001",
 * "request_id": "384737389",
 * "cipher_data": "6do+ugfyF1wHPkVS0NCWBfgIWuZkNMvgYAchtQ+lynmwPw5+c/WLHdzoKyUAbHz2MF6XdDBI79NJIOPYTw2vWQ==",
 * "base64_iv": "F1wHPkVS0NCWBfgIWuZkNM",
 * "signature": "27b2608d59008c437ef40ee1df89868016b054f534e73eee01fe7e81b4016d5a"
 * }
 * * Response from server:
 * {
 * "code": 0,
 * "message": "Thành công",
 * "cipher_data": "6do+ugfyF1wHPkVS0NCWBfgIWuZkNMvgYAchtQ+lynmwPw5+c/WLHdzoKyUAbHz2MF6XdDBI79NJIOPYTw2vWQ=="
 * "signature": "64d00f3583201bfab1c369ef8baccd1e442c106917cf14c6f1936900b73e2f07"
 * }
 * *
 */

public class WincoreEncryptionInterceptor implements Interceptor {
    Logger log = Logger.getLogger(WincoreEncryptionInterceptor.class.getName());

    public static final okhttp3.MediaType JSON = MediaType.get("application/json; charset=utf-8");
    public static ObjectMapper mapper = new ObjectMapper();
    private final String secretKey;

    public WincoreEncryptionInterceptor(String secretKey) {
        this.secretKey = secretKey;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request original = chain.request();
        RequestBody body = original.body();
        if (!(body instanceof WinCoreRequestBody<?> winCoreRequestBody)) {
            return chain.proceed(original);
        }

        EncryptedRequestBody encryptedRequestBody;
        try {
            encryptedRequestBody= encryptData(winCoreRequestBody.getValue());
            log.log(Level.FINER,"Encrypted request body: " + encryptedRequestBody);
        } catch (Exception e) {
            throw new IOException(e);
        }

        // Create new request body
        RequestBody newBody = RequestBody.create(
                JSON,
               mapper.writeValueAsBytes(encryptedRequestBody)
        );

        // Build new request
        Request newRequest = original.newBuilder()
                .method(original.method(), newBody)
                .build();

        return chain.proceed(newRequest);
    }

    protected EncryptedRequestBody encryptData(RequestDataWrapper<?> value) throws Exception {
        var cryption = new Cryption();
        byte[] iv = CryptLib.generateIV();
        String ivStr = Base64.getEncoder().encodeToString(iv);
        String jsonData = mapper.writeValueAsString(value.getData());
        String encryptedData = CryptLib.encrypt(jsonData, secretKey, iv);
        String rawReqSignature = "merchant_id=" + value.getMerchantId() +
                "&request_id=" + value.getRequestId() +
                "&cipher_data=" + encryptedData +
                "&base64_iv=" + ivStr;
        return EncryptedRequestBody.builder()
                .merchantId(value.getMerchantId())
                .requestId(value.getRequestId())
                .cipherData(encryptedData)
                .base64Iv(ivStr)
                .signature(cryption.hmacSha256(rawReqSignature, secretKey))
                .build();
    }


}

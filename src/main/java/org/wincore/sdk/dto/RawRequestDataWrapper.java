package org.wincore.sdk.dto;

import java.io.Serializable;
import java.util.Objects;

public class RawRequestDataWrapper<T extends Serializable> implements RequestDataWrapper<T> {
    private String merchantId;
    private String requestId;
    private T data;

    public RawRequestDataWrapper() {
    }

    public RawRequestDataWrapper(String merchantId, String requestId, T data) {
        this.merchantId = merchantId;
        this.requestId = requestId;
        this.data = data;
    }

    @Override
    public String getRequestId() {
        return Objects.requireNonNull(requestId);
    }

    @Override
    public String getMerchantId() {
        return Objects.requireNonNull(merchantId);
    }

    @Override
    public T getData() {
        return Objects.requireNonNull(data);
    }
}


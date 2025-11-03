package org.wincore.sdk.dto;

import java.io.Serializable;

public interface RequestDataWrapper<T extends Serializable> {
    String getRequestId();
    String getMerchantId();
    T getData();
}


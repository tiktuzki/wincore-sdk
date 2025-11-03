package org.wincore.sdk.dto.data;

import java.io.Serializable;

public class QueryTransactionPayload implements Serializable {
    private String order_id;

    public QueryTransactionPayload() {
    }

    public QueryTransactionPayload(String order_id) {
        this.order_id = order_id;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }
}


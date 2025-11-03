package org.wincore.sdk.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;

import java.io.IOException;
import java.io.Serializable;

public class WinCoreRequestBody<T extends Serializable> extends RequestBody {
    public static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    public static ObjectMapper objectMapper = new ObjectMapper();

    private final RequestDataWrapper<T> value;

    public WinCoreRequestBody(RequestDataWrapper<T> value) {
        this.value = value;
    }

    public RequestDataWrapper<T> getValue() {
        return value;
    }

    @Override
    public MediaType contentType() {
        return JSON;
    }

    @Override
    public void writeTo(BufferedSink bufferedSink) throws IOException {
        bufferedSink.write(objectMapper.writeValueAsBytes(value));
    }

}

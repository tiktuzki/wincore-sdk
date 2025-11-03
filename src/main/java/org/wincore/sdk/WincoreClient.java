package org.wincore.sdk;

import okhttp3.*;

import java.io.IOException;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class WincoreClient {
    private String secretKey;
    private final OkHttpClient httpClient;
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    public WincoreClient(String secretKey) {
        this.secretKey = secretKey;
        this.httpClient = new OkHttpClient.Builder()
                .callTimeout(Duration.ofSeconds(30))
                .connectTimeout(Duration.ofSeconds(10))
                .readTimeout(Duration.ofSeconds(30))
                .build();
    }

    public void call() {

    }

    /**
     * Make a synchronous POST request with JSON body. Caller is responsible for handling IOExceptions.
     *
     * @param url      the full request URL
     * @param jsonBody the JSON payload as string
     * @return the response body as string (may be empty). Caller should not rely on this for very large responses.
     * @throws IOException when network/IO error occurs or non-successful HTTP response is returned
     */
    public String callSync(String url, String jsonBody) throws IOException {
        Objects.requireNonNull(url, "url must not be null");
        Request request = buildPostRequest(url, jsonBody);
        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected HTTP code: " + response.code() + " body: " + (response.body() != null ? response.body().string() : "<empty>"));
            }
            return response.body() != null ? response.body().string() : "";
        }
    }

    public CompletableFuture<String> callAsync(String url, String jsonBody) {
        Objects.requireNonNull(url, "url must not be null");
        Request request = buildPostRequest(url, jsonBody);
        CompletableFuture<String> future = new CompletableFuture<>();
        httpClient.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                future.completeExceptionally(e);
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                try (Response r = response) {
                    if (!r.isSuccessful()) {
                        future.completeExceptionally(new IOException("Unexpected HTTP code: " + r.code() + " body: " + (r.body() != null ? r.body().string() : "<empty>")));
                        return;
                    }
                    future.complete(r.body() != null ? r.body().string() : "");
                }
            }
        });
        return future;
    }

    private Request buildPostRequest(String url, String jsonBody) {
        RequestBody body = RequestBody.create(JSON, jsonBody != null ? jsonBody : "");
        Request.Builder b = new Request.Builder()
                .url(url)
                .post(body);
        if (secretKey != null && !secretKey.isEmpty()) {
            b.header("Authorization", "Bearer " + secretKey);
        }
        b.header("Content-Type", "application/json");
        return b.build();
    }
}

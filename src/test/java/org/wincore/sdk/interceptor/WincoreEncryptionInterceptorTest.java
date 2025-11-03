package org.wincore.sdk.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Pair;
import mockwebserver3.MockWebServer;
import okhttp3.OkHttpClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.invocation.InvocationOnMock;
import org.wincore.sdk.crypto.CryptLib;
import org.wincore.sdk.dto.EncryptedRequestBody;
import org.wincore.sdk.dto.RawRequestDataWrapper;
import org.wincore.sdk.dto.data.CreateAccountPayload;
import org.wincore.sdk.dto.data.FingerprintEnrollment;
import org.wincore.sdk.dto.data.SendOtpPayload;

import java.io.IOException;
import java.io.Serializable;
import java.util.Base64;
import java.util.List;

import static kotlin.TuplesKt.to;
import static org.assertj.core.api.Assertions.assertThat;

public class WincoreEncryptionInterceptorTest {
    private MockWebServer mockWebServer;
    private OkHttpClient client;
    private String secretKey;
    private ObjectMapper objectMapper;

    @Mock
    static MockedStatic<CryptLib> cryptLib = Mockito.mockStatic(CryptLib.class, Mockito.withSettings()
            .defaultAnswer(InvocationOnMock::callRealMethod));

    @BeforeEach
    void setUp() throws IOException {
        mockWebServer = new MockWebServer();
        mockWebServer.start();

        secretKey = "okSTGOQyxuLShIqhqVhooQZgNvqmAFsJ";
        objectMapper = new ObjectMapper();

        // Create OkHttpClient with WincoreEncryptionInterceptor
        client = new OkHttpClient.Builder()
                .addInterceptor(new WincoreEncryptionInterceptor(secretKey))
                .build();
    }

    @AfterEach
    void tearDown() throws IOException {
        mockWebServer.shutdown();
    }

    @Test
    void testInterceptor() throws Exception {
        String merchantId = "10001";
        String requestId = "384737389";
        String iv = "eOsxcn9eClXjSxCy2YHKkg==";
        Pair<Serializable, String> otp = to(new SendOtpPayload(
                "0989337468",
                "1001",
                "101"
        ), "{\"merchantId\":\"10001\",\"requestId\":\"384737389\",\"cipherData\":\"CLFhqhPybQ6iebAynMjYjdJ42Stll/dU4USI6hxnqshNV+tWJj0fIXwBJbS9+Bj5o2sZhYqbiwy9Ub56/bJAZQPCxHaXz1kPYQS/VAVUXBoI3t8ubd9L1n7OKpWd1ymx\",\"base64Iv\":\"eOsxcn9eClXjSxCy2YHKkg==\",\"signature\":\"8aa2bea82526e309129b200a6e0cf82b1797142b9f9946a677c7231836cc8bb2\"}");

        Pair<Serializable, String> crateAccount = to(CreateAccountPayload.builder()
                        .phoneNumber("0989337468")
                        .code("123456")
                        .idCard("312091245")
                        .name("Nguyen Van A")
                        .fpEnrollments(List.of(
                                new FingerprintEnrollment("1", " AwFZIYlywA7ABoACgAKAAAAAAAAAAAAAAAAAAAAAgACAAIAAwADAAAAAAACJAAUgUmMgBQIhGwNQhxhePhHV3nKSG144G8C+J6GRfj6wRP52MVw "),
                                new FingerprintEnrollment("2", " AwFZIYlywA7ABoACgAKAAAAAAAAAAAAAAAAAAAAAgACAAIAAwADAAAAAAACJAAUgUmMgBQIhGwNQhxhePhHV3nKSG144G8C+J6GRfj6wRP52MVw ")
                        ))
                        .posId("10")
                        .storeId("11")
                        .build()
                , "{\"merchantId\":\"10001\",\"requestId\":\"384737389\",\"cipherData\":\"gEANh57DEhK4cUWW5VOPPydw4aYWtJGaq2sePDeH3vFyErg8G8xXcsrRMXAeOsNN86r/wXTT/yG5C1Sbq2RiQ5qSN/WMdw3+9EimhktNgifWQOs4T+v4x2qjmCU4JvVp\",\"base64Iv\":\"eOsxcn9eClXjSxCy2YHKkg==\",\"signature\":\"831650d375cebe777b2a74405d9dd0b3bcac0a17e3adedd745c06bf7710e441f\"}");

        cryptLib.when(CryptLib::generateIV).thenReturn(Base64.getDecoder().decode(iv));

        List<Pair<Serializable, String>> data = List.of(otp);
        for (Pair<Serializable, String> tuple : data) {
            RawRequestDataWrapper<?> wrapper = new RawRequestDataWrapper<>(
                    merchantId,
                    requestId,
                    tuple.component1()
            );
            testEncryptData(wrapper, tuple.component2());
        }
        cryptLib.close();
    }

    void testEncryptData(RawRequestDataWrapper<?> wrapper, String expectedJson) throws Exception {
        // given
        var interceptor = new WincoreEncryptionInterceptor(secretKey);

        // when
        EncryptedRequestBody rs = interceptor.encryptData(wrapper);

        // then
        System.out.println("================== Encrypted Request =================");
        System.out.println(rs);
        assertThat(WincoreEncryptionInterceptor.mapper.writeValueAsString(rs))
                .isEqualTo(expectedJson);
    }

}

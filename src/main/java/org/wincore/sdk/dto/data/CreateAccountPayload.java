package org.wincore.sdk.dto.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccountPayload implements Serializable {
    @JsonProperty("phone_number")
    private String phoneNumber;
    private String code;
    private String idCard;
    private String name;
    private List<FingerprintEnrollment> fpEnrollments;
    @JsonProperty("post_id")
    private String posId;
    @JsonProperty("store_id")
    private String storeId;
    public static final String account_type = "create_account";
}


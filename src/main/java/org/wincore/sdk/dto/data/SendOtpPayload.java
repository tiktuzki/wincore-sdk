package org.wincore.sdk.dto.data;

import lombok.*;

import java.io.Serializable;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SendOtpPayload implements Serializable {
    private final String action_type = "send_otp";
    private String phone_number;
    private String store_id;
    private String pos_id;
}

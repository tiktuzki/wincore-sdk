@file:Suppress("PLUGIN_IS_NOT_ENABLED")

package org.wincore.sdk.dto

import java.io.Serializable;


//data class EncryptedRequest(
//    val merchant_id: String,
//    val request_id: String,
//    // either cipher_data + base64_iv + signature OR plain "data" (when not encrypted)
//    val cipher_data: String? = null,
//    val base64_iv: String? = null,
//    val signature: String? = null,
//    // Some examples use merchant_ref_id / merchant_ref_id spelling differences
//    val merchant_ref_id: String? = null,
//    // raw (unencrypted) payload used locally before encryption; typically omitted when sending
//    @Polymorphic
//    val data? = null
//)



data class EncryptedResponse(
    val code: Int,
    val message: String,
    val cipher_data: String? = null,
    val base64_iv: String? = null,
    val signature: String? = null
)

// --------------------
// Polymorphic payload interface & implementations
// --------------------
//@Serializable
//sealed interface ActionPayload {
//    val action_type: String
//}

// 1. send_otp


// 2. create_account (includes fingerprint enrollments)


// 3. balance inquiry


// 4. payment

// 5. cashin



// 6. cashout


// 7. change_fingerprint


// 8. refund
// 9. close_account


// 10. query_transaction


// --------------------
// Example: decrypted response payloads (generic)
// The spec returns cipher_data which, when decrypted, will typically yield
// an object depending on action_type. Below are some suggested generic DTOs.
// Adjust / extend with real response fields if you have them.
// --------------------
//data class DecryptedResponseEnvelope(
//    val code: Int,
//    val message: String,
//    val merchant_id: String? = null,
//    val request_id: String? = null,
//    // when the server returns a decrypted `data` object
//    val data: Map<String, @Polymorphic Any>? = null
//)


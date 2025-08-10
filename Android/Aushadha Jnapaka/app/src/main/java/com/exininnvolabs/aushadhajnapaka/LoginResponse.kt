package com.exininnvolabs.aushadhajnapaka.data.model

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val token: String? = null // optional, in case your API sends a token
)


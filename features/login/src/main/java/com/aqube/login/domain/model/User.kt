package com.aqube.login.domain.model

import androidx.annotation.Keep

@Keep
data class User(val id: String = "", val fullName: String = "", val email: String = "", val photo: String? = null)

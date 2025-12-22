package com.aguitto.maviflowarchitecture.domain

import com.squareup.moshi.JsonClass

abstract class NetworkResponse(open val status: String, open val error: String?)

@JsonClass(generateAdapter = true)
data class CardsResponse(
    override val status: String,
    override val error: String?,
    val cardsList: List<Card>
) : NetworkResponse(status, error)
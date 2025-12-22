package com.aguitto.maviflowarchitecture.domain

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Card(
    val title: String,
    val description: String,
    val image: String?,
    val rarity: String?,
    val health: Int?,
    val attack: Int?
)



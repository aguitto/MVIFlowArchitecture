package com.aguitto.maviflowarchitecture.domain

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CardSkill(
    val name: String,
    val description: String,
    val cost: Int,
    val damage: Int,
    val healing: Int
)

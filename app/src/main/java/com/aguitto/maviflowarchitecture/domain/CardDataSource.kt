package com.aguitto.maviflowarchitecture.domain

import android.content.Context
import com.squareup.moshi.Moshi
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

@ViewModelScoped
class CardDataSource @Inject constructor(@ApplicationContext private val context: Context) {

    val retrieveCards: Flow<Card> = flow {
        val jsonContent = context.assets.open("cards.json").bufferedReader().readText()
        val fromJson =
            Moshi.Builder().build().adapter(CardsResponse::class.java).fromJson(jsonContent)
        fromJson?.cardsList.orEmpty().onEach {
            emit(it)
        }
    }.flowOn(Dispatchers.IO)
}
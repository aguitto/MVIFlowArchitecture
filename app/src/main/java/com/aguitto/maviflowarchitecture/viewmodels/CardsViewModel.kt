package com.aguitto.maviflowarchitecture.viewmodels

import androidx.lifecycle.ViewModel
import com.aguitto.maviflowarchitecture.domain.Card
import com.aguitto.maviflowarchitecture.domain.CardDataSource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CardsViewModel @Inject constructor(private val cardDataSource: CardDataSource) : ViewModel() {
    private val _cards = MutableStateFlow<List<Card>>(emptyList())
    val cards: StateFlow<List<Card>> = _cards

    private val _error = MutableStateFlow<String>("")
    val error: StateFlow<String> = _error

    private val job = SupervisorJob()
    private val scope = CoroutineScope(Dispatchers.IO + job)

    fun retrieveCards(): Job = scope.launch {
        cardDataSource.retrieveCards
            .catch { e ->
                _error.emit("Error retrieving cards : ${e.message}")
            }.collect {
                _cards.value += it
            }
    }

    override fun onCleared() {
        super.onCleared()
        job.cancel()
    }

}
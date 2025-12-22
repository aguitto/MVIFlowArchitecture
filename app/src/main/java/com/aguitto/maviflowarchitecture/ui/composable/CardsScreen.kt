package com.aguitto.maviflowarchitecture.ui.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aguitto.maviflowarchitecture.viewmodels.CardsViewModel


@Composable
fun CardsScreenView(modifier: Modifier = Modifier, viewModel: CardsViewModel = viewModel()) {

    val cards = viewModel.cards.collectAsState()
    val errorMessage = viewModel.error.collectAsState()

    LaunchedEffect(viewModel, 0) {
        viewModel.retrieveCards()
    }

    Column(modifier = modifier.padding(16.dp)) {
        if (errorMessage.value.isNotEmpty()) {
            Text(
                text = errorMessage.value,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp)
            )
        }
        cards.value.forEach { card ->
            Card(modifier) {
                Text(text = card.title)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    CardsScreenView()
}
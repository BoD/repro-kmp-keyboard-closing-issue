package org.example.project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview
fun App() {
  MaterialTheme {
    Scaffold(
      modifier = Modifier
        .imePadding(),
      topBar = {
        TopAppBar(
          title = {
            Text(text = "Compose")
          },
        )
      }
    )
    { innerPadding ->
      Box(
        modifier = Modifier
          .padding(innerPadding),
      ) {
        Column(
          modifier = Modifier.fillMaxSize(),
        ) {
          LazyVerticalGrid(
            modifier = Modifier
              .weight(1F)
              .fillMaxWidth(),
            columns = GridCells.Adaptive(minSize = 96.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            val items = List(300) { index -> "Item $index" }
            items(items) { item ->
              GridItem(item)
            }
          }

          OutlinedTextField(
            modifier = Modifier
              .fillMaxWidth()
              .padding(16.dp),
            value = "",
            onValueChange = {},
          )
        }
      }
    }
  }
}

@Composable
private fun GridItem(
  text: String,
) {
  Card(
    modifier = Modifier.aspectRatio(1f),
    onClick = {
      println("Clicked on $text")
    },
  ) {
    Column(
      modifier = Modifier
        .padding(8.dp)
        .fillMaxSize(),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Text(
        style = MaterialTheme.typography.headlineSmall,
        textAlign = TextAlign.Center,
        text = text,
      )
    }
  }
}

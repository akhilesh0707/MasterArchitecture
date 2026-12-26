package com.aqube.presentation.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aqube.presentation.R

@Composable
fun EmptyScreenView(emptyMessage: Int) {
  Box(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.Center
  ) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
      Image(
        modifier = Modifier.size(100.dp),
        painter = painterResource(R.drawable.ic_empty),
        contentDescription = "Empty icon"
      )
      Text(
        modifier = Modifier.padding(top = 60.dp, bottom = 16.dp),
        text = stringResource(R.string.no_result),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.bodyMedium
      )
      Text(
        modifier = Modifier.padding(bottom = 16.dp),
        text = stringResource(id = emptyMessage),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.bodySmall
      )
    }
  }
}

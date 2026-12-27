package com.aqube.presentation.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aqube.domain.model.ErrorMessage
import com.aqube.presentation.R

@Composable
fun ErrorFullScreenView(errorMessage: ErrorMessage, retryAction: () -> Unit) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(
        color = Color.White
      ),
    contentAlignment = Alignment.Center
  ) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
      Image(
        modifier = Modifier.size(150.dp),
        painter = painterResource(R.drawable.ic_error),
        contentDescription = "Error icon"
      )
      Text(
        modifier = Modifier.padding(bottom = 16.dp),
        text = stringResource(R.string.cannot_proceed),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.bodyMedium
      )
      Text(
        modifier = Modifier.padding(bottom = 16.dp),
        text = errorMessage.message,
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.bodySmall
      )
      Button(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 16.dp, end = 16.dp),
        onClick = { retryAction() }
      ) {
        Text(text = stringResource(R.string.retry_button_label))
      }
    }
  }
}

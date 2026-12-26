package com.aqube.presentation.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.aqube.domain.model.ErrorMessage
import com.aqube.presentation.R

@Composable
fun ErrorPopupView(errorMessage: ErrorMessage, retryAction: () -> Unit) {
  var showDialog by remember { mutableStateOf(true) }
  fun dismissDialog() {
    showDialog = false
  }

  if (showDialog) {
    Dialog(
      onDismissRequest = {},
      properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false),
      content = {
        Box(
          modifier = Modifier
            .padding(all = 16.dp)
            .fillMaxSize(),
          contentAlignment = Alignment.Center
        ) {
          Box(
            modifier = Modifier
              .aspectRatio(1f)
              .padding(all = 16.dp)
              .fillMaxSize(0.8f)
              .background(
                color = Color.White,
                shape = RoundedCornerShape(size = 8.dp)
              ),
            contentAlignment = Alignment.Center
          ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Image(
                modifier = Modifier.size(100.dp),
                painter = painterResource(R.drawable.ic_error),
                contentDescription = "Error icon"
              )
              Text(
                modifier = Modifier.padding(top = 60.dp, bottom = 16.dp),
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
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
              ) {
                Button(
                  modifier = Modifier
                    .padding(8.dp)
                    .weight(1f),
                  onClick = { retryAction() }
                ) {
                  Text(text = stringResource(R.string.retry_button_label))
                }
                Button(
                  modifier = Modifier
                    .padding(8.dp)
                    .weight(1f),
                  onClick = { dismissDialog() }
                ) {
                  Text(text = stringResource(R.string.dismiss_button_label))
                }
              }
            }
          }
        }
      }
    )
  }
}

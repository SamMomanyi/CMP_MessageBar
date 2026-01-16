package org.example.project.app

import ContentWithMessageBar
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource

import cmp_messagebar.composeapp.generated.resources.Res
import cmp_messagebar.composeapp.generated.resources.compose_multiplatform
import org.example.project.Greeting
import rememberMessageBarState

@Composable
@Preview
fun App() {
    MaterialTheme {
        var messageBarState = rememberMessageBarState()
        ContentWithMessageBar(messageBarState = messageBarState){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Button(
                    onClick = {
                        messageBarState.addSuccess("Successfully Authenticated!")
                    }
                ){
                    Text(text = "Success TOP")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {messageBarState.addError(Exception("Network unavailable"))}
                ){
                    Text(text = "Error TOP")
                }
            }
        }
    }
}
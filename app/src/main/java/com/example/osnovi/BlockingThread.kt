package com.example.osnovi

import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun BlockingThread() {
    var counter by remember { mutableStateOf(0) }
    Column() {
        Button(
            onClick = {
                var number = 1.0
                for (i in 1..500_000_000) {
                    number *= 1.0000001
                }
            }
        ) {
            Text("Pokreni racunanje")
        }
        Button(
            onClick = {
                counter++
            }
        ){
            Text("Vrednost countera: $counter")
        }
    }
}
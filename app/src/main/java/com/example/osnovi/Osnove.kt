package com.example.osnovi

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun CustomButton(){
   // var counter = mutableStateOf(0)
    var counter by rememberSaveable {   mutableStateOf(0) }
    var counter2 by remember {   mutableStateOf(0) }

    Column() {
        androidx.compose.material3.Button(
            onClick = {
                counter++
            }
        ) {
            Text(
                "Uvecaj vrednost ${counter}"
            )
        }

        androidx.compose.material3.Button(
            onClick = {
                counter2++
            }
        ) {
            Text(
                "Uvecaj vrednost counter2 ${counter2}"
            )
        }

    }
}
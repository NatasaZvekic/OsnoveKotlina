package com.example.osnovi

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun FirstCallback(callBack: (String) -> (Unit)){
    Column() {
        Button(onClick = {
            callBack("Z")
        }) {
            Text("Pretrazi sve studentkinje")
        }
        Button(onClick = {
            callBack("M")
        }) {
            Text("Pretrazi sve studente")
        }
    }
}

@Composable
fun SecondCallback(callBack : () -> (String)){
   Button(
       onClick = {
           val vrednost = callBack()
           println("Procitana vrednost je $vrednost")
       }
   ) {
       Text("Pretrazi studente")
   }
}

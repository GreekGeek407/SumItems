package com.example.sumitems

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.collection.emptyLongSet
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sumitems.ui.theme.SumItemsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SumItemsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SumItemsScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SumItemsScreen(
    modifier: Modifier = Modifier
){
    var price1 by remember { mutableStateOf("") }
    var price2 by remember { mutableStateOf("") }
    var price3 by remember { mutableStateOf("") }
    var subtotal by remember {mutableStateOf(0.0)}
    var tax by remember {mutableStateOf(0.0)}
    var total by remember {mutableStateOf(0.0)}
    Column(
        modifier = modifier.fillMaxSize(),

    ) {
        Row(
            modifier = modifier
        ) {
            Text(
                text = "Item #1: ",
                fontSize = 30.sp
            )
            TextField(
                value = price1,
                onValueChange = {price1 = it},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }
        Row(
            modifier = modifier
        ) {
            Text(
                text = "Item #2: ",
                fontSize = 30.sp
            )
            TextField(
                value = price2,
                onValueChange = {price2 = it},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

            )
        }
        Row(
                modifier = modifier.padding(bottom = 30.dp)
                ) {
            Text(
                text = "Item #3: ",
                fontSize = 30.sp
            )
            TextField(
                value = price3,
                onValueChange = {price3 = it},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

            )
        }
        Row(

        ){
            Text(
                text = "Subtotal:",
                textAlign = TextAlign.Left
            )
            Text(
                text = String.format("$%.2f", subtotal),
                textAlign = TextAlign.Right
            )
        }
        Row(
            modifier = modifier.padding(bottom = 20.dp)
        ){
            Text(
                text = String.format("$%.2f", tax),
                textAlign = TextAlign.Left
            )
            Text(
                text = String.format("$%.2f", tax),
                textAlign = TextAlign.Right
            )
        }
        Row(

        ){
            Text(
                text = "Total:",
                textAlign = TextAlign.Left
            )
            Text(
                text = String.format("$%.2f", total),
                textAlign = TextAlign.Right
            )
        }
        Button(
            onClick = {
                subtotal = price1.toDouble() + price2.toDouble() + price3.toDouble()
                tax = subtotal * 0.06
                total = subtotal + tax
            }
        ) {
            Text("Calculate")
        }
    }
}

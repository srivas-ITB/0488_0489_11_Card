package com.example.app11_Card

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app11_Card.ui.theme.CheckInfo
import com.example.app11_Card.ui.theme.MyApp_Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp_Theme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyExample(modifier = Modifier.padding( innerPadding))
                }
            }
        }
    }
}


@Composable
fun MyExample(modifier: Modifier = Modifier) {
    Column(
        Modifier.fillMaxSize().verticalScroll( rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Spacer(modifier = Modifier.padding(10.dp))

        MyCard_1()
        MyCard_2()
        MyCard_3()

        Spacer(modifier = Modifier.padding(10.dp))
        Text("--------")
    }
}

@Composable
fun MyCard_1() {
    Text("Card bàsica")
    Card(
        Modifier.fillMaxWidth().padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Column(Modifier.padding(8.dp)) {
            Text(text = "Title", fontSize = 24.sp, fontWeight = FontWeight.Bold,
                textDecoration = TextDecoration.Underline)
            Text(text = "Subtitle", fontSize = 20.sp, fontStyle = FontStyle.Italic)
            Text(text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.",
                maxLines = 3)
        }
    }

}

@Composable
fun MyCard_2() {
    Text("Card modificada")
    Card(
        Modifier.fillMaxWidth().padding(16.dp), shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(
            containerColor = Color.Cyan,
            contentColor = Color.Red
        ),
        border = BorderStroke(5.dp, Color.Yellow),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        // Posar aquí el contingut de la Card
        Column(Modifier.padding(8.dp)) {
            Text(text = "Title", fontSize = 24.sp, fontWeight = FontWeight.Bold,
                textDecoration = TextDecoration.Underline)
            Text(text = "Subtitle", fontSize = 20.sp, fontStyle = FontStyle.Italic)
            Text(text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.",
                maxLines = 3)
        }
    }
}


@Composable
fun MyCard_3() {
    Text("Llista de 10 cards")

    repeat (10) {

        Card(
            Modifier.fillMaxWidth().padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Gray,
                contentColor = Color.Blue
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            // Posar aquí el contingut de la Card
            Column(Modifier.padding(8.dp)) {
                Text(
                    text = "Title $it", fontSize = 24.sp, fontWeight = FontWeight.Bold,
                    textDecoration = TextDecoration.Underline
                )
                Text(text = "Subtitle $it", fontSize = 20.sp, fontStyle = FontStyle.Italic)
                Text(
                    text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.",
                    maxLines = 3
                )
            }
        }
    }
}

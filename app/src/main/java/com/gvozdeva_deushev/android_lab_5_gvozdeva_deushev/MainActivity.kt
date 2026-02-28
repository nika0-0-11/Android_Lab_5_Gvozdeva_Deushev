package com.gvozdeva_deushev.android_lab_5_gvozdeva_deushev

import android.icu.text.CaseMap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gvozdeva_deushev.android_lab_5_gvozdeva_deushev.ui.theme.Android_Lab_5_Gvozdeva_DeushevTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun TitleBlock() {
    Column(
        modifier = Modifier
            .padding(top = 150.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Пример Compose-приложения",
            fontSize = 25.sp
        )
        Text(
            text = "Row, Column, Size, ARGB"
        )
    }

}

@Composable
fun MainScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TitleBlock()
        Spacer(modifier = Modifier.height(250.dp))
        ColorRow()
        Spacer(modifier = Modifier.height(50.dp))
        CombinedBlock()
    }
}

@Composable
fun ColorRow() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(25.dp)
    ) {
        ColorBox(Color(0xFFFF0000))
        ColorBox(Color(0x8000FF0D))
        ColorBox(Color(0xFF0055FF))
    }
}

@Composable
fun ColorBox(color: Color) {
    Box(
        modifier = Modifier
            .size(85.dp)
            .background(color),
        contentAlignment = Alignment.Center
    ) {}
}

@Composable
fun CombinedBlock() {
    Row {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(top = 100.dp)
                .background(Color.Gray)
        ) {
            Text(
                text = "Левая кнопка"
            )
            Text(
                text = "Текст 1"
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(top = 100.dp)
                .background(Color.Gray),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "Правая кнопка"
            )
            Text(
                text = "Текст 2"
            )
        }

    }
}
        /*setContent {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(text = "Scaffold example")}
                    )
                },
                floatingActionButton = {
                    FloatingActionButton(onClick = { }) {
                        Text(text = "+")
                    }
                }
            ) { paddingValues ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    verticalArrangement = Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Основное содержимое экрана")
                }
            }
            }
        }
    }
*//*val symbols = "Hello world".filter { it.isLetter() }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
                    .background(color = Color.LightGray),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    for (char in symbols) {
                        Text(
                            modifier = Modifier
                                .background(color = Color.Gray)
                                .padding(top = 48.dp, start = 16.dp, end = 16.dp)
                                .width(100.dp),
                            text = char.toString(),
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.DarkGray,
                            fontSize = 20.sp,
                            letterSpacing = 24.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    for (char in symbols.reversed()) {
                        Text(
                            modifier = Modifier
                                .background(color = Color.Gray)
                                .padding(top = 48.dp, start = 16.dp, end = 16.dp)
                                .width(100.dp),
                            text = char.toString(),
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.Red,
                            fontSize = 20.sp,
                            letterSpacing = 24.sp
                        )
                    }
                }*//*
*//*Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color(0xFFFF0000))
                )

                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color(0x80FF0000))
                )
            }*//*

    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        Android_Lab_5_Gvozdeva_DeushevTheme {
            Greeting("Android")
        }
    }*/
package com.sandeep.sixforms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sandeep.sixforms.ui.theme.SixFormsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SixFormsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SixFormsScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SixFormsScreen(
    modifier: Modifier = Modifier
) {
    var selectedForm by remember { mutableStateOf<FormType?>(null) }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Buttons row/column
        Button(onClick = { selectedForm = FormType.FORM1 }) { Text("Form 1") }
        Button(onClick = { selectedForm = FormType.FORM2 }) { Text("Form 2") }
        Button(onClick = { selectedForm = FormType.FORM3 }) { Text("Form 3") }
        Button(onClick = { selectedForm = FormType.FORM4 }) { Text("Form 4") }
        Button(onClick = { selectedForm = FormType.FORM5 }) { Text("Form 5") }
        Button(onClick = { selectedForm = FormType.FORM6 }) { Text("Form 6") }


        when (selectedForm) {
            FormType.FORM1 -> Form1Composable()
            FormType.FORM2 -> Form2Composable()
            FormType.FORM3 -> Form3Composable()
            FormType.FORM4 -> Form4Composable()
            FormType.FORM5 -> Form5Composable()
            FormType.FORM6 -> Form6Composable()
            null -> Text("Koi form select karo")
        }
    }
}

enum class FormType { FORM1, FORM2, FORM3, FORM4, FORM5, FORM6 }







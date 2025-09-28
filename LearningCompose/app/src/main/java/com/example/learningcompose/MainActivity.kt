package com.example.learningcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.learningcompose.ui.theme.LearningComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningComposeTheme {
                    Greeting(
                        name = "Android",
                    )

            }
        }
    }
}

@Composable
fun Greeting(name: String) {

   Button(onClick = {},
       Modifier.size(100.dp,50.dp)) {
           Text("Hellow.")
   }




    //----------------------------------------------------------------------//
//   Text("Hello Word",
//       modifier = Modifier.padding(100.dp)
//           .background(color = Color.Red)
//           //.size(100.dp,30.dp)
//           //.fillMaxWidth(),
//           .width(600.dp)
//           .height(100.dp)
//       ,
//       textAlign = TextAlign.Center,
//       color = Color.Blue,
//       fontStyle = FontStyle.Italic,
//       fontFamily = FontFamily.SansSerif,
//   )

    //----------------------------------------------------------------------//


  //  var clickCount = remember { mutableStateOf(0) }

//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center,
//        modifier = Modifier.fillMaxSize()
//    ) {
//        Text("Hello, $name!")
//        Button(onClick = { clickCount.value++ }) {
//            Text("Clicked ${clickCount.value} times")
//        }
//    }

    //----------------------------------------------------------------------//

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LearningComposeTheme {
        Greeting("Android")
    }
}
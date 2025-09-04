package com.example.jetpackcompose

import android.R.attr.bottom
import android.R.attr.contentDescription
import android.R.attr.name
import android.R.attr.text
import android.R.id.message
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompose.ui.theme.JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    JetpackImage(
                    heading = "Jetpack Compose tutorial",
                    content = "Jetpack Compose is a modern toolkit for building native Android UI. Compose" +
                            " simplifies and accelerates UI development on Android with less code, powerful" +
                            " tools, and intuitive Kotlin APIs.",
                    moreContent = "In this tutorial, you build a simple UI component with declarative functions." +
                            " You call Compose functions to say what elements you want and the Compose" +
                            " compiler does the rest. Compose is built around Composable functions. These" +
                            " functions let you define your app\'s UI programmatically because they let you" +
                            " describe how it should look and provide data dependencies, rather than focus" +
                            " on the process of the UI\'s construction, such as initializing an element" +
                            " and then attaching it to a parent. To create a Composable function, you add" +
                            " the @Composable annotation to the function name."
                )
                }
            }
        }
    }
}

@Composable
fun JetpackText(heading: String, content: String, moreContent: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier
    ) {
    Text(
        text = heading,
        fontSize = 24.sp,
        textAlign = TextAlign.Justify,
        modifier =  Modifier
            .padding(8.dp)
    )
    Text(
        text = content,
        textAlign = TextAlign.Justify,
        modifier = Modifier
            .padding(8.dp)

    )
        Text(
        text = moreContent,
        textAlign = TextAlign.Justify,
        modifier = Modifier
            .padding(8.dp)
    )
  }
}
@Composable
fun JetpackImage(heading: String, content: String, moreContent: String, modifier:Modifier = Modifier){
    val image = painterResource(R.drawable.jetpack_compose)
    Column{
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.FillWidth
        )
        JetpackText(
        heading = heading,
        content = content,
        moreContent = moreContent,
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)

        )
   }
}

@Preview(showBackground = true)
@Composable
fun JetpackComposePreview() {
    JetpackComposeTheme {
        JetpackImage(
            heading = "Jetpack Compose tutorial",
            content = "Jetpack Compose is a modern toolkit for building native Android UI. Compose" +
                    " simplifies and accelerates UI development on Android with less code, powerful" +
                    " tools, and intuitive Kotlin APIs.",
            moreContent = "In this tutorial, you build a simple UI component with declarative functions." +
                    " You call Compose functions to say what elements you want and the Compose" +
                    " compiler does the rest. Compose is built around Composable functions. These" +
                    " functions let you define your app\'s UI programmatically because they let you" +
                    " describe how it should look and provide data dependencies, rather than focus" +
                    " on the process of the UI\'s construction, such as initializing an element" +
                    " and then attaching it to a parent. To create a Composable function, you add" +
                    " the @Composable annotation to the function name."
        )
    }
}
package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCardTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Cyan
                ) {
                    Greeting("Android")
//                    ContactDetails(name = "")
                }
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.ic_launcher_foreground)
        Column {
            modifier
            Alignment.CenterHorizontally
            Image(
                painter = image,
                contentDescription = null,
                alignment = Alignment.Center
            )
            Text(
                text = "Hello $name!",
                modifier = modifier
            )
            Text(
                text = "Hello $name!",
                modifier = modifier
            )
        }
}

//@Composable
//fun ContactDetails(name: String, modifier: Modifier = Modifier){
//    val image = painterResource(R.drawable.ic_launcher_foreground)
//    Column {
//        Alignment.CenterHorizontally
//        Row {
//            Arrangement.SpaceEvenly
//            Image(
//                painter = image,
//                contentDescription = null
//            )
//            Text(
//                text = "Hello $name!",
//                modifier = modifier
//            )
//        }
//    }
//    Row{
//        Arrangement.SpaceEvenly
//        Image(
//            painter = image,
//            contentDescription =null
//        )
//        Text(
//            text = "Hello $name!",
//            modifier = modifier
//        )
//    }
//    Row{
//        Arrangement.SpaceEvenly
//        Image(
//            painter = image,
//            contentDescription =null
//        )
//        Text(
//            text = "Hello $name!",
//            modifier = modifier
//        )
//    }
//}

@Preview(showBackground = true, backgroundColor = 0xFF00FF99, showSystemUi = true)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        Greeting("Android")
//        ContactDetails(name = "socialmedia@gmail.com")
    }
}
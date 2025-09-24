package com.example.birthdayappcomposable

import android.os.Build
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Animation
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.keyframes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.birthdayappcomposable.ui.theme.BirthdayAppComposableTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BirthdayAppComposableTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
                MyApp()
            }
        }
    }
}

@Composable
fun MyApp() {
    BirthdayApp()
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun BirthdayApp() {
    var isVisible by remember { mutableStateOf(false) }
    var nameText = remember { mutableStateOf("") }
    val offsetX = remember { Animatable(0f) }
    val coroutineScope = rememberCoroutineScope()
    val View = LocalView.current
    val context= LocalContext.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier= Modifier.fillMaxSize()
    ) {
        Text(
            if (isVisible) {

                "Happy Birthday ${nameText.value}"

            }
            else {
                ""

            }
            ,modifier = Modifier
                .offset(offsetX.value.dp, 0.dp)
            ,fontSize = 25.sp
        )
        if (!isVisible) {
            TextField(
                value = nameText.value,
                onValueChange = { nameText.value = it },
                label = { Text("Enter your name") },

                singleLine = true,
//                modifier = Modifier.fillMaxWidth()
            )
        }
        if (isVisible) {
            Image(
                painter = painterResource(R.drawable.birthday_cake),
                contentDescription = null, modifier = Modifier.size(200.dp)
            )
        }

        Button(onClick = {
            isVisible= !isVisible
            animateText(offsetX, coroutineScope, View)
        }) {Text("click Here")}
    }
}

private val shakeKeyframes: AnimationSpec<Float> = keyframes {
    durationMillis = 800
    val easing = FastOutLinearInEasing

    for (i in 1..8) {
        val x = when (i % 3) {
            0 -> 4f
            1 -> -4f
            else -> 0f
        }
        x at durationMillis / 10 * i with easing
    }
}

private fun animateText(
    offset: Animatable<Float, AnimationVector1D>,
    coroutineScope: CoroutineScope,
    view: View? = null,
) {
    coroutineScope.launch {
        offset.animateTo(
            targetValue = 0f,
            animationSpec = shakeKeyframes,
        )
    }
//    view?.let {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
//            view.performHapticFeedback(HapticFeedbackConstants.REJECT)
//        } else {
//            view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
//        }
//    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BirthdayAppComposableTheme {
//        Greeting("Android")
        BirthdayApp()
    }
}
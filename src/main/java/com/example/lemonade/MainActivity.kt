package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.R
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                LemonadeApp()
            }
        }
    }
}

@Composable
fun LemonadeApp() {
    var currentStage by remember { mutableStateOf(1) }

    var requiredSqueezes by remember { mutableStateOf(Random.nextInt(2, 5)) }

    var squeezeCount by remember { mutableStateOf(0) }


    val textResource: Int
    val imageResource: Int
    val contentDescriptionResource: Int
    var isSqueezePhase = false

    when (currentStage) {
        1 -> {
            textResource = R.string.tap_tree
            imageResource = R.drawable.lemon_tree
            contentDescriptionResource = R.string.desc_tree
        }
        2 -> {
            textResource = R.string.tap_squeeze
            imageResource = R.drawable.lemon_squeeze
            contentDescriptionResource = R.string.desc_lemon
            isSqueezePhase = true
        }
        3 -> {
            textResource = R.string.tap_drink
            imageResource = R.drawable.lemon_drink
            contentDescriptionResource = R.string.desc_drink
        }
        else -> {
            textResource = R.string.tap_restart
            imageResource = R.drawable.lemon_restart
            contentDescriptionResource = R.string.desc_empty
        }
    }

    LemonadeScreen(
        textLabel = stringResource(textResource),
        imageDrawable = imageResource,
        contentDescription = stringResource(contentDescriptionResource),
        onImageClick = {
            when (currentStage) {

                1 -> {
                    currentStage = 2
                }
                2 -> {
                    squeezeCount++
                    if (squeezeCount >= requiredSqueezes) {
                        currentStage = 3
                        squeezeCount = 0
                    }
                }
                3 -> {
                    currentStage = 4
                }
                4 -> {
                    currentStage = 1
                    requiredSqueezes = Random.nextInt(2, 5)
                }
            }
        },
        isSqueezePhase = isSqueezePhase,
        squeezesLeft = requiredSqueezes - squeezeCount
    )
}

@Composable
fun LemonadeScreen(
    textLabel: String,
    imageDrawable: Int,
    contentDescription: String,
    onImageClick: () -> Unit,
    isSqueezePhase: Boolean,
    squeezesLeft: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        var displayText = textLabel

        if (isSqueezePhase) {
            displayText = "$textLabel. Faltan $squeezesLeft toques."
        }

        Text(
            text = displayText,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(imageDrawable),
            contentDescription = contentDescription,
            modifier = Modifier
                .clickable(onClick = onImageClick)
                .background(
                    color = Color(0xFFC9E265),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(32.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadeAppPreview() {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        LemonadeApp()
    }
}

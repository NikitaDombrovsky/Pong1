package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import org.jetbrains.compose.resources.painterResource

import pong.composeapp.generated.resources.Res
import pong.composeapp.generated.resources.compose_multiplatform

const val W = 600f;
const val H = 600f
//const val PAD_W = 20f;
//const val PAD_H = 180f;
const val PAD_M = 20f

@Composable
@Preview
fun App(
    playerInput: State<Float>
) {
    MaterialTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) {
            var state by remember {
                mutableStateOf(
                    GameState(
                        ball = Ball(300f, 300f, -6f, -10f),
                        left = Paddle(300f),
                        right = Paddle(300f)
                    )
                )
            }
            LaunchedEffect(Unit) {
                while (true) {
                    withFrameNanos { }
                    state = state.updateGame(playerInput.value)
                    delay(16)
                }
            }
            GameScreen(state)

        }
    }
}


@Composable
@Preview
fun GameScreen(state: GameState) {
    val b = state.ball
    val l = state.left
    val r = state.right
    Box(
        modifier = Modifier.fillMaxSize()
            .background(Color.Black)
    ) {
        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {
            drawRect(
                Color.White,
                topLeft = Offset(PAD_M, l.y),
                size = Size(l.width, l.height)
            )
            drawRect(
                Color.White,
                topLeft = Offset(W - PAD_M - r.width, r.y),
                size = Size(r.width, r.height)
            )
            drawCircle(
                Color.White,
                radius = b.radius,
                center = Offset(b.x, b.y)
            )
        }
    }
}

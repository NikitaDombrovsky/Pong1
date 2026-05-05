package org.example.project

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateSetOf
import androidx.compose.runtime.remember
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    val keysPressed = remember { mutableStateSetOf<Key>() }
    val playerInput = remember { derivedStateOf {
        when {
            Key.DirectionUp in keysPressed -> -10f
            Key.DirectionDown in keysPressed -> 10f
            else -> 0f
        }
    }}
    Window(
        onCloseRequest = ::exitApplication,
        title = "Pong",
        onKeyEvent = { e->
            when(e.type){
                KeyEventType.KeyDown ->keysPressed.add(e.key)
                KeyEventType.KeyUp ->keysPressed.remove(e.key)
            }
            true

        }
    ) {
        App(playerInput = playerInput)
    }
}
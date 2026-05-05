package org.example.project


data class Ball(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    val radius: Float = 12f
)
data class Paddle(
    var y: Float,
    val width: Float = 20f,
    val height: Float = 170f
)


data class GameState(
    var ball: Ball,
    val left: Paddle,
    val right: Paddle,
    val leftScore: Int = 0,
    val rightScore: Int = 0,

)
fun GameState.updateGame(
    playerInput: Float
): GameState {



    val newLeft = left.copy(
        y = (left.y + playerInput).coerceIn(0f, 600f - left.height)
    )

    val newRight = right.copy(
        y = when {
            ball.y > right.y -> right.y + 8f
            ball.y < right.y -> right.y - 8f
            else -> right.y
        }
    )

    // Двигаем шарик
    val newBall = ball.copy(
        x = ball.x + ball.vx,
        y = ball.y + ball.vy,
    )

    // Отскок от верхней и нижней стены
    val bouncedBall = when {
        newBall.y - newBall.radius <= 0f ->
            newBall.copy(y = newBall.radius, vy = -newBall.vy)
        newBall.y + newBall.radius >= 600f ->
            newBall.copy(y = 600f - newBall.radius, vy = -newBall.vy)
        else -> newBall
    }

    // Гол — шарик вышел за левую или правую границу
    val afterGoal = when {
        bouncedBall.x < 0f -> copy(
            ball = ball.copy(x = 300f, y = 300f, vx = 6f, vy = 10f),
            left = newLeft,
            right = newRight,
            rightScore = rightScore + 1
        )
        bouncedBall.x > 600f -> copy(
            ball = ball.copy(x = 300f, y = 300f, vx = -6f, vy = 10f),
            left = newLeft,
            right = newRight,
            leftScore = leftScore + 1
        )
        else -> copy(ball = bouncedBall, left = newLeft, right = newRight)
    }

    // Коллизия с ракетками
    return afterGoal.handlePaddleCollision()
}

fun GameState.handlePaddleCollision(): GameState {
    val b = ball
    val paddleX = 28f           // x-центр левой ракетки
    val paddleRight = 572f      // x-центр правой ракетки

    // Левая ракетка
    if (b.vx < 0 &&
        b.x - b.radius <= paddleX + left.width / 2 &&
        b.y >= left.y &&
        b.y <= left.y + left.height
    ) {
        return copy(ball = b.copy(vx = -b.vx))
    }

    // Правая ракетка
    if (b.vx > 0 &&
        b.x + b.radius >= paddleRight - right.width / 2 &&
        b.y >= right.y &&
        b.y <= right.y + right.height
    ) {
        return copy(ball = b.copy(vx = -b.vx))
    }

    return this

}
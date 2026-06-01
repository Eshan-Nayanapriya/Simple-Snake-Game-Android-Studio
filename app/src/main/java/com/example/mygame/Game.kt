package com.example.mygame

class Game {
    // Game state variables
    var direction = Direction.UP // Initial direction
    var snakeBody = mutableListOf<SnakeSegment>( // Snake body segments
        SnakeSegment(0f, 0f) // Head
    )
    var foodX = 0f
    var foodY = 0f
    var score = 0

    // Game constants
    val blockSize = 50f // Size of each snake segment

    // Game logic methods
    fun update() {
        val head = snakeBody.first()
        var newX = head.x
        var newY = head.y
        when (direction) {
            Direction.UP -> newY -= blockSize
            Direction.DOWN -> newY += blockSize
            Direction.LEFT -> newX -= blockSize
            Direction.RIGHT -> newX += blockSize
        }

        // Check for collision with walls
        if (newX < 0 || newX >= blockSize * (AppConstants.gameWidth - 1) ||
            newY < 0 || newY >= blockSize * (AppConstants.gameHeight - 1)) {
            gameOver()
            return
        }

        // Check for collision with itself (except the head)
        if (snakeBody.subList(1, snakeBody.size).any { it.x == newX && it.y == newY }) {
            gameOver()
            return
        }

        // Check for eating food
        if (newX == foodX && newY == foodY) {
            snakeBody.add(SnakeSegment(newX, newY)) // Grow the snake
            placeFood()
            score++
        } else {
            if (snakeBody.size > 1) {
                snakeBody.removeAt(snakeBody.size - 1) // Move the snake
            }
            snakeBody.add(0, SnakeSegment(newX, newY))
        }
    }

    fun changeDirection(newDirection: Direction) {
        if (isValidDirectionChange(direction, newDirection)) {
            direction = newDirection
        }
    }

    private fun isValidDirectionChange(current: Direction, new: Direction): Boolean {
        // Prevent opposite directions (avoid immediate turnbacks)
        return !(current == Direction.UP && new == Direction.DOWN ||
                current == Direction.DOWN && new == Direction.UP ||
                current == Direction.LEFT && new == Direction.RIGHT ||
                current == Direction.RIGHT && new == Direction.LEFT)
    }

    private fun gameOver() {
        // Handle game over logic (reset score, etc.)
        snakeBody = mutableListOf(SnakeSegment(0f, 0f))
        direction = Direction.UP
        foodX = 0f
        foodY = 0f
        score = 0
    }

    private fun placeFood() {
        foodX = (0 until AppConstants.gameWidth).random().toFloat() * blockSize
        foodY = (0 until AppConstants.gameHeight).random().toFloat() * blockSize
    }
}

data class SnakeSegment(val x: Float, val y: Float)

enum class Direction {
    UP, DOWN, LEFT, RIGHT
}

object AppConstants {
    val gameWidth = 15 // Number of horizontal blocks in the game area
    val gameHeight = 10 // Number of vertical blocks in the game area
}
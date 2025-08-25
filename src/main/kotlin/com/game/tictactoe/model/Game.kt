package com.game.tictactoe.model

import java.time.LocalDateTime

class Game(
    val boardSize: Int = 3,
    val vsComputer: Boolean = false
) {
    var board: Array<Array<Cell>> = Array(boardSize) { Array(boardSize) { Cell.EMPTY } }
    var currentPlayer: Player = Player.X
    var gameState: GameState = GameState.ONGOING
    var winner: Player? = null
    val startTime: LocalDateTime = LocalDateTime.now()
    var endTime: LocalDateTime? = null

    fun makeMove(row: Int, col: Int): Boolean {
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) return false
        if (board[row][col] != Cell.EMPTY) return false
        if (gameState != GameState.ONGOING) return false

        board[row][col] = if (currentPlayer == Player.X) Cell.X else Cell.O

        if (checkWin(row, col)) {
            gameState = GameState.WIN
            winner = currentPlayer
            endTime = LocalDateTime.now()
        } else if (isBoardFull()) {
            gameState = GameState.DRAW
            endTime = LocalDateTime.now()
        } else {
            currentPlayer = if (currentPlayer == Player.X) Player.O else Player.X
        }

        return true
    }

    private fun checkWin(row: Int, col: Int): Boolean {
        val currentCell = board[row][col]

        if (board[row].all { it == currentCell }) return true

        if (board.all { it[col] == currentCell }) return true

        if (row == col) {
            if ((0 until boardSize).all { i -> board[i][i] == currentCell }) return true
        }

        if (row + col == boardSize - 1) {
            if ((0 until boardSize).all { i -> board[i][boardSize - 1 - i] == currentCell }) return true
        }

        return false
    }

    private fun isBoardFull(): Boolean {
        return board.all { row -> row.all { it != Cell.EMPTY } }
    }

    fun reset() {
        board = Array(boardSize) { Array(boardSize) { Cell.EMPTY } }
        currentPlayer = Player.X
        gameState = GameState.ONGOING
        winner = null
        endTime = null
    }
}
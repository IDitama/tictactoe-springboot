package com.game.tictactoe.service

import com.game.tictactoe.model.Cell
import com.game.tictactoe.model.Game
import org.springframework.stereotype.Service
import kotlin.random.Random

@Service
class AIPlayerService {

    fun makeMove(game: Game): Pair<Int, Int> {
        val board = game.board
        val boardSize = game.boardSize

        for (i in 0 until boardSize) {
            for (j in 0 until boardSize) {
                if (board[i][j] == Cell.EMPTY) {
                    // Simulate move
                    board[i][j] = Cell.O
                    if (checkWin(board, i, j, boardSize)) {
                        board[i][j] = Cell.EMPTY
                        return Pair(i, j)
                    }
                    board[i][j] = Cell.EMPTY
                }
            }
        }

        for (i in 0 until boardSize) {
            for (j in 0 until boardSize) {
                if (board[i][j] == Cell.EMPTY) {
                    board[i][j] = Cell.X
                    if (checkWin(board, i, j, boardSize)) {
                        board[i][j] = Cell.EMPTY
                        return Pair(i, j)
                    }
                    board[i][j] = Cell.EMPTY
                }
            }
        }

        val emptyCells = mutableListOf<Pair<Int, Int>>()
        for (i in 0 until boardSize) {
            for (j in 0 until boardSize) {
                if (board[i][j] == Cell.EMPTY) {
                    emptyCells.add(Pair(i, j))
                }
            }
        }

        return if (emptyCells.isNotEmpty()) {
            emptyCells[Random.nextInt(emptyCells.size)]
        } else {
            Pair(0, 0)
        }
    }

    private fun checkWin(board: Array<Array<Cell>>, row: Int, col: Int, boardSize: Int): Boolean {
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
}

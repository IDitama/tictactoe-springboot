package com.game.tictactoe.dto

import com.game.tictactoe.model.Game

data class GameResponse(
    val board: Array<Array<String>>,
    val currentPlayer: String,
    val gameState: String,
    val winner: String?,
    val boardSize: Int,
    val vsComputer: Boolean
) {
    companion object {
        fun fromGame(game: Game): GameResponse {
            return GameResponse(
                board = game.board.map { row -> row.map { it.name }.toTypedArray() }.toTypedArray(),
                currentPlayer = game.currentPlayer.name,
                gameState = game.gameState.name,
                winner = game.winner?.name,
                boardSize = game.boardSize,
                vsComputer = game.vsComputer
            )
        }
    }
}
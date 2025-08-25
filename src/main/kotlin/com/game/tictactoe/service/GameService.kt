package com.game.tictactoe.service

import com.game.tictactoe.model.*
import com.game.tictactoe.repository.GameHistoryRepository
import org.springframework.stereotype.Service
import java.time.Duration
import java.time.LocalDateTime

@Service
class GameService(
    private val gameHistoryRepository: GameHistoryRepository,
    private val aiPlayerService: AIPlayerService
) {
    private var currentGame: Game? = null

    fun startNewGame(boardSize: Int, vsComputer: Boolean): Game {
        currentGame = Game(boardSize, vsComputer)
        return currentGame!!
    }

    fun getCurrentGame(): Game? = currentGame

    fun makeMove(row: Int, col: Int): Boolean {
        val game = currentGame ?: return false

        if (game.makeMove(row, col)) {
            if (game.vsComputer && game.gameState == GameState.ONGOING && game.currentPlayer == Player.O) {
                val aiMove = aiPlayerService.makeMove(game)
                game.makeMove(aiMove.first, aiMove.second)
            }

            if (game.gameState != GameState.ONGOING) {
                saveGameHistory(game)
            }

            return true
        }
        return false
    }

    private fun saveGameHistory(game: Game) {
        val duration = Duration.between(game.startTime, game.endTime ?: LocalDateTime.now())
        val winner = when {
            game.winner != null -> game.winner.toString()
            game.gameState == GameState.DRAW -> "DRAW"
            else -> "UNKNOWN"
        }

        val history = GameHistory(
            boardSize = game.boardSize,
            vsComputer = game.vsComputer,
            winner = winner,
            durationSeconds = duration.seconds
        )

        gameHistoryRepository.save(history)
    }

    fun getGameHistory(): List<GameHistory> {
        return gameHistoryRepository.findAllByOrderByCreatedAtDesc()
    }

    fun resetGame() {
        currentGame?.reset()
    }
}

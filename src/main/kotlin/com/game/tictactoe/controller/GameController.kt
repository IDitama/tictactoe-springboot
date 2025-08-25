package com.game.tictactoe.controller

import com.game.tictactoe.dto.*
import com.game.tictactoe.service.GameService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

@Controller
@RequestMapping("/game")
class GameController(private val gameService: GameService) {

    @GetMapping
    fun gameHome(model: Model): String {
        model.addAttribute("gameRequest", GameRequest())
        return "index"
    }

    @PostMapping("/start")
    fun startGame(@ModelAttribute gameRequest: GameRequest, model: Model): String {
        val validSizes = setOf(3, 5, 9)
        val boardSize = if (gameRequest.boardSize in validSizes) gameRequest.boardSize else 3

        val game = gameService.startNewGame(boardSize, gameRequest.vsComputer)
        model.addAttribute("game", GameResponse.fromGame(game))
        model.addAttribute("boardSize", boardSize)
        return "game"
    }

    @PostMapping("/move")
    fun makeMove(@ModelAttribute gameRequest: GameRequest, model: Model): String {
        val game = gameService.getCurrentGame()

        if (game != null && gameRequest.row != null && gameRequest.col != null) {
            val row = gameRequest.row
            val col = gameRequest.col

            gameService.makeMove(row, col)

            val updatedGame = gameService.getCurrentGame()
            if (updatedGame != null) {
                model.addAttribute("game", GameResponse.fromGame(updatedGame))
                model.addAttribute("boardSize", updatedGame.boardSize)
            }
        } else {
            return "redirect:/game"
        }

        return "game"
    }

    @GetMapping("/history")
    fun gameHistory(model: Model): String {
        val history = gameService.getGameHistory()
        model.addAttribute("history", history)
        return "history"
    }

    @PostMapping("/reset")
    fun resetGame(): String {
        gameService.resetGame()
        return "redirect:/game"
    }
}
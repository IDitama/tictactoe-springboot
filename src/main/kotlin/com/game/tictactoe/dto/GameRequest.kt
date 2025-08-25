package com.game.tictactoe.dto

data class GameRequest(
    var boardSize: Int = 3,
    var vsComputer: Boolean = false,
    var row: Int = -1,
    var col: Int = -1
)
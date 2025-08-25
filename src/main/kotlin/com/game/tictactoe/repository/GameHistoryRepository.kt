package com.game.tictactoe.repository

import com.game.tictactoe.model.GameHistory
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface GameHistoryRepository : JpaRepository<GameHistory, Long> {
    fun findAllByOrderByCreatedAtDesc(): List<GameHistory>
}
package com.game.tictactoe.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "game_history")
data class GameHistory(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val boardSize: Int? = null,

    @Column(nullable = false)
    val vsComputer: Boolean? = null,

    @Column(nullable = false)
    val winner: String? = null,

    @Column(nullable = false)
    val durationSeconds: Long? = null,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
) {
}
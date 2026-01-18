package com.example.assignment1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView
    private lateinit var btnPlayAgain: Button
    private lateinit var buttons: Array<Button>

    private var xTurn = true
    private var moves = 0
    private var gameOver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.tvStatus)
        btnPlayAgain = findViewById(R.id.btnPlayAgain)

        buttons = arrayOf(
            findViewById(R.id.b0), findViewById(R.id.b1), findViewById(R.id.b2),
            findViewById(R.id.b3), findViewById(R.id.b4), findViewById(R.id.b5),
            findViewById(R.id.b6), findViewById(R.id.b7), findViewById(R.id.b8)
        )

        buttons.forEach { button ->
            button.setOnClickListener { onCellClicked(button) }
        }

        btnPlayAgain.setOnClickListener { resetGame() }

        resetGame()
    }

    private fun onCellClicked(button: Button) {
        if (gameOver) return
        if (button.text.isNotEmpty()) return

        if (xTurn) {
            button.text = "X"
            button.setTextColor(0xFFE53935.toInt()) // red
        } else {
            button.text = "O"
            button.setTextColor(0xFF1E5BFF.toInt()) // blue
        }

        moves++

        val winner = checkWinner()
        if (winner != null) {
            tvStatus.text = "$winner wins!"
            gameOver = true
            btnPlayAgain.visibility = View.VISIBLE
            disableBoard()
            return
        }

        if (moves == 9) {
            tvStatus.text = "Draw!"
            gameOver = true
            btnPlayAgain.visibility = View.VISIBLE
            return
        }

        xTurn = !xTurn
        tvStatus.text = if (xTurn) "X's turn" else "O's turn"
    }

    private fun checkWinner(): String? {
        val lines = arrayOf(
            intArrayOf(0, 1, 2),
            intArrayOf(3, 4, 5),
            intArrayOf(6, 7, 8),
            intArrayOf(0, 3, 6),
            intArrayOf(1, 4, 7),
            intArrayOf(2, 5, 8),
            intArrayOf(0, 4, 8),
            intArrayOf(2, 4, 6)
        )

        for (line in lines) {
            val a = buttons[line[0]].text.toString()
            val b = buttons[line[1]].text.toString()
            val c = buttons[line[2]].text.toString()

            if (a.isNotEmpty() && a == b && b == c) return a
        }
        return null
    }

    private fun resetGame() {
        xTurn = true
        moves = 0
        gameOver = false

        buttons.forEach {
            it.text = ""
            it.setTextColor(0xFF111111.toInt())
            it.isEnabled = true
        }

        tvStatus.text = "X's turn"
        btnPlayAgain.visibility = View.GONE
    }

    private fun disableBoard() {
        buttons.forEach { it.isEnabled = false }
    }
}

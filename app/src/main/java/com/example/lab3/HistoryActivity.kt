package com.example.lab3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val tvHistory = findViewById<TextView>(R.id.tv_history_content)
        val btnBack = findViewById<Button>(R.id.btn_back_history)
        val btnClear = findViewById<Button>(R.id.btn_clear_history)

        loadHistory(tvHistory)

        btnBack.setOnClickListener { finish() }

        btnClear.setOnClickListener {
            deleteFile("history.txt")
            tvHistory.text = "Сховище порожнє"
            Toast.makeText(this, "Історію очищено", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadHistory(textView: TextView) {
        try {
            val fileInput = openFileInput("history.txt")
            val reader = BufferedReader(InputStreamReader(fileInput))
            val sb = StringBuilder()
            var line: String?
            while (reader.readLine().also { line = it } != null) {
                sb.append(line).append("\n")
            }
            fileInput.close()

            if (sb.isEmpty()) textView.text = "Сховище порожнє"
            else textView.text = sb.toString()

        } catch (e: Exception) {
            textView.text = "Сховище порожнє"
        }
    }
}
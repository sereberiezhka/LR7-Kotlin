package com.example.lr7_kotlin

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu

class MainActivity : AppCompatActivity() {

    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textView = findViewById(R.id.textView)
        val btnPopup = findViewById<Button>(R.id.btnPopup)

        // Обработка PopupMenu
        btnPopup.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.inflate(R.menu.popupmenu)
            popup.setOnMenuItemClickListener { item ->
                textView.text = "Popup: ${item.title}"
                true
            }
            popup.show()
        }
    }

    // Создание основного меню
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    // Обработка нажатий основного меню
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_lang1 -> textView.text = "Вы выбрали Java!"
            R.id.action_lang2 -> textView.text = "Вы выбрали Kotlin!"
            R.id.action_lang3 -> textView.text = "Вы выбрали Python!"
            R.id.action_settings -> textView.text = "Настройки"
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }
}
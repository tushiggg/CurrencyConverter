package com.example.currencyconverter

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.mainpage)

        setupToolbar()
        setupCategoryCards()
    }

    private fun setupToolbar() {
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.app_name)
    }

    private fun setupCategoryCards() {
        // Euro card
        findViewById<CardView>(R.id.cardEuro).setOnClickListener {
            openConverter()
        }
        // Pound card
    }

    private fun openConverter() {
        val intent = Intent(this, CurrencyConverterActivity::class.java)
        startActivity(intent)
    }

}
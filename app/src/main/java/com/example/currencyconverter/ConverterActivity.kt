package com.example.currencyconverter

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat

class CurrencyConverterActivity : AppCompatActivity() {

    private lateinit var toolbar: Toolbar
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var editInput: EditText
    private lateinit var editResult: EditText
    private lateinit var btnConvert: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.converter)

        // Initialize views
        toolbar = findViewById(R.id.toolbar)
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        editInput = findViewById(R.id.editInput)
        editResult = findViewById(R.id.editResult)
        btnConvert = findViewById(R.id.btnConvert)

        // Back arrow
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.navigationIcon?.setTint(ContextCompat.getColor(this, R.color.white))
        toolbar.setNavigationOnClickListener { finish() }
        supportActionBar?.title = "Currency Converter"

        // Currency list
        val currencies = arrayOf(
            "MNT","USD", "EUR", "GBP", "JPY", "CNY", "RUB", "KRW", "AUD", "CHF", "CAD", "SGD", "SEK", "TRY", "HKD"
        )
        // Exchange rates relative to USD
        val rates:Map<String, Double> = mapOf(
            "MNT" to 3591.39,
            "USD" to 1.0,
            "EUR" to 0.85954,
            "GBP" to 0.746713,
            "JPY" to 151.049385,
            "CNY" to 7.11783,
            "RUB" to 80.858601,
            "KRW" to 1424.536284,
            "AUD" to 1.537658,
            "CHF" to 0.793194,
            "CAD" to 1.41,
            "SGD" to 1.29,
            "SEK" to 9.44,
            "TRY" to 41.95,
            "HKD" to 7.77
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        btnConvert.setOnClickListener {
            val value = editInput.text.toString().toDoubleOrNull() ?: 0.0
            val from = spinnerFrom.selectedItem.toString()
            val to = spinnerTo.selectedItem.toString()

            val result = convertCurrency(value, from, to, rates)
            editResult.setText("%.2f".format(result))
        }
    }

    private fun convertCurrency(value: Double, from: String, to: String, rates: Map<String, Double>): Double {
        val usdValue = value / (rates[from] ?: 1.0) // Convert to USD first
        return usdValue * (rates[to] ?: 1.0)       // Convert to target currency
    }
}

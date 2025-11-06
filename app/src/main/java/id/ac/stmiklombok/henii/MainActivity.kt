package id.ac.stmiklombok.henii

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etFahrenheit = findViewById<EditText>(R.id.etFahrenheit)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnConvert.setOnClickListener {
            val inputText = etFahrenheit.text.toString()

            if (inputText.isEmpty()) {
                Toast.makeText(this, "Masukkan suhu dulu!", Toast.LENGTH_SHORT).show()
            } else {
                val fahrenheit = inputText.toDouble()
                val celsius = (fahrenheit - 32) * 5 / 9
                tvResult.text = "Hasil: %.2f °C".format(celsius)
            }
        }
    }
}
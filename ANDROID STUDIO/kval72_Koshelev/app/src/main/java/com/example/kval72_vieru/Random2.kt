package com.example.kval72_vieru

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class Random2 : AppCompatActivity() {

    private lateinit var textviewRandom: TextView
    private lateinit var textviewLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_random2)

        textviewRandom = findViewById(R.id.textview_random)
        textviewLabel = findViewById(R.id.textview_label)

        showRandomNumber()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    companion object {
        const val TOTAL_COUNT = "total_count"
    }

    private fun showRandomNumber() {
        val count = intent.getIntExtra(TOTAL_COUNT, 0)
        val random = Random(seed = 0)
        var randomInt = 0
        if (count > 0) {
            randomInt = random.nextInt(until = count + 1)
        }
        textviewRandom.text = randomInt.toString()
        textviewLabel.text = getString(R.string.random_heading, count)
    }

}
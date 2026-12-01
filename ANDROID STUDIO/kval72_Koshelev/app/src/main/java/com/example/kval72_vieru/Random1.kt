package com.example.kval72_vieru

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Random1 : AppCompatActivity() {

    private lateinit var random_chislo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_random1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        random_chislo = findViewById(R.id.random_chislo)

    }

    fun menu_random2(view: View) {
        val menu_random2 = Intent(this, Random2::class.java)
        startActivity(menu_random2)
    }

    fun countMe(view: View) {
        val countString = random_chislo.text.toString()
        var count: Int = Integer.parseInt(countString)
        count++
        random_chislo.text = count.toString();
    }

    fun minusMe(view: View) {
        val countString = random_chislo.text.toString()
        var count: Int = Integer.parseInt(countString)
        count--
        random_chislo.text = count.toString();
    }

    fun randomMe(view: View) {
        val randomIntent = Intent(this, Random2::class.java)

        val countString: String = random_chislo.text.toString()
        val count: Int = Integer.parseInt(countString)

        randomIntent.putExtra(Random2.TOTAL_COUNT, count)
        startActivity(randomIntent)

    }

}
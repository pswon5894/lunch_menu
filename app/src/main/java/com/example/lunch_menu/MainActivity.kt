package com.example.lunch_menu

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.content.Intent
import android.view.View
import androidx.activity.OnBackPressedCallback
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    var timeEndBack: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Recommend
        var recommendBtn = findViewById<Button>(R.id.selectBtn)
        recommendBtn.setOnClickListener {
            val nextIntent = Intent(this, SelectActivity::class.java)
            startActivity(nextIntent)
        }

        // Total
        var totalBtn = findViewById<Button>(R.id.totalMenuBtn)
        totalBtn.setOnClickListener {
            val nextIntent = Intent(this, TotalActivity::class.java)
            startActivity(nextIntent)
        }
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    private val onBackPressedCallback = object : OnBackPressedCallback(true) {
        override fun handleOnBackPressed() {
            var totalView = findViewById<View>(R.id.main)
            if (System.currentTimeMillis() - timeEndBack > 3000) {
                timeEndBack = System.currentTimeMillis()
                Snackbar.make(totalView, "뒤로가기 버튼을 한번 더 누르면 종료됩니다.", Snackbar.LENGTH_LONG).show()
            } else {
                finish()
            }
        }

    }
}
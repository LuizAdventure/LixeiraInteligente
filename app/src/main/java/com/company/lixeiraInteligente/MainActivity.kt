package com.company.lixeiraInteligente

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.company.lixeiraInteligente.ui.map.MapFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportFragmentManager.beginTransaction()
            .replace(R.id.container, MapFragment())
            .commit()
    }
}

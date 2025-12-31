package com.yogesh.routecard_atc

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.yogesh.routecard_atc.ui.RouteCardFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Load RouteCardFragment
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, RouteCardFragment())
            .commit()
    }
}

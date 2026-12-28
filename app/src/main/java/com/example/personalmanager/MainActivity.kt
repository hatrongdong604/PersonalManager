package com.example.personalmanager

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.personalmanager.ui.ExpenseFragment
import com.example.personalmanager.ui.TaskFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContentView(R.layout.activity_main)

    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
        val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
        insets
    }

    val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

    if (savedInstanceState == null) {
        showFragment(TaskFragment())
    }

    bottomNav.setOnItemSelectedListener { item ->
        when (item.itemId) {
            R.id.nav_tasks -> {
                showFragment(TaskFragment())
                true
            }
            R.id.nav_expenses -> {
                showFragment(ExpenseFragment())
                true
            }
            else -> false
        }
    }
}

private fun showFragment(fragment: Fragment) {
    supportFragmentManager.beginTransaction()
        .replace(R.id.fragmentContainer, fragment)
        .commit()
}
}
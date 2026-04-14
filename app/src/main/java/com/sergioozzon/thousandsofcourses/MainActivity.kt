package com.sergioozzon.thousandsofcourses

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.navOptions
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.sergioozzon.thousandsofcourses.feature.courses.R.id
import com.sergioozzon.thousandsofcourses.ui.auth.AuthFragment

class MainActivity : AppCompatActivity(), AuthFragment.AuthNavigator {
    private lateinit var navHostFragment: NavHostFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        applySystemInsets()

        navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigation.setupWithNavController(navHostFragment.navController)
        navHostFragment.navController.addOnDestinationChangedListener { _, destination, _ ->
            bottomNavigation.visibility = if (destination.id == R.id.AuthFragment) {
                View.GONE
            } else {
                View.VISIBLE
            }
        }
    }

    override fun onAuthSuccess() {
        navHostFragment.navController.navigate(
            id.courses_nav_graph, null, navOptions {
                popUpTo(R.id.AuthFragment) {
                    inclusive = true
                }
                launchSingleTop = true
            })
    }

    private fun applySystemInsets() {
        val main = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.updatePadding(
                top = systemBars.top, bottom = systemBars.bottom
            )
            insets
        }
    }

}

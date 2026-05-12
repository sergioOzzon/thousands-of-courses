package com.sergioozzon.thousandsofcourses

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.navOptions
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.sergioozzon.thousandsofcourses.ui.auth.AuthFragment

class MainActivity : AppCompatActivity(), AuthFragment.AuthNavigator {
    private lateinit var navHostFragment: NavHostFragment
    private lateinit var bottomNavigation: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        applySystemInsets()

        navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        bottomNavigation = findViewById(R.id.bottomNavigation)
        setupBottomNavigation()
        setupBackNavigation()
    }

    private fun setupBottomNavigation() {
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.CoursesFragment,
                R.id.FavoritesFragment,
                R.id.ProfileFragment -> {
                    navigateToMainTab(item.itemId)
                    true
                }

                else -> false
            }
        }

        navHostFragment.navController.addOnDestinationChangedListener { _, destination, _ ->
            bottomNavigation.visibility = if (destination.id == R.id.AuthFragment) {
                View.GONE
            } else {
                View.VISIBLE
            }

            val selectedTabId = when (destination.id) {
                R.id.CoursesFragment,
                R.id.CourseDetailsFragment -> R.id.CoursesFragment

                R.id.FavoritesFragment -> R.id.FavoritesFragment
                R.id.ProfileFragment -> R.id.ProfileFragment
                else -> null
            }
            selectedTabId?.let { bottomNavigation.menu.findItem(it).isChecked = true }
        }
    }

    override fun onAuthSuccess() {
        navHostFragment.navController.navigate(
            R.id.courses_nav_graph, null, navOptions {
                popUpTo(R.id.AuthFragment) {
                    inclusive = true
                }
                launchSingleTop = true
            })
    }

    private fun setupBackNavigation() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                when (navHostFragment.navController.currentDestination?.id) {
                    R.id.AuthFragment -> finish()
                    R.id.CoursesFragment -> moveTaskToBack(true)
                    else -> navigateToCourses()
                }
            }
        })
    }

    private fun navigateToMainTab(destinationId: Int) {
        if (destinationId == R.id.CoursesFragment) {
            navigateToCourses()
            return
        }

        val navController = navHostFragment.navController
        if (navController.currentDestination?.id == destinationId) return

        navController.navigate(destinationId, null, navOptions {
            popUpTo(R.id.CoursesFragment) {
                inclusive = false
            }
            launchSingleTop = true
        })
    }

    private fun navigateToCourses() {
        val navController = navHostFragment.navController
        if (navController.currentDestination?.id == R.id.CoursesFragment) return

        if (!navController.popBackStack(R.id.CoursesFragment, false)) {
            navController.navigate(R.id.CoursesFragment, null, navOptions {
                launchSingleTop = true
            })
        }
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

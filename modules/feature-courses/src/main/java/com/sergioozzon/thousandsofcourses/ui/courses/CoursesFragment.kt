package com.sergioozzon.thousandsofcourses.ui.courses

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.sergioozzon.thousandsofcourses.feature.courses.R
import org.koin.androidx.viewmodel.ext.android.viewModel

class CoursesFragment : Fragment() {

    companion object {
        fun newInstance() = CoursesFragment()
    }

    private val viewModel: CoursesViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(viewModel)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return inflater.inflate(R.layout.fragment_courses, container, false)
    }

}

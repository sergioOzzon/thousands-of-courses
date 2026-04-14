package com.sergioozzon.thousandsofcourses.ui.courseDetails

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.sergioozzon.thousandsofcourses.feature.courses.databinding.FragmentCourseDetailsBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class CourseDetailsFragment : Fragment() {

    companion object {
        fun newInstance() = CourseDetailsFragment()
    }

    private val viewModel: CourseDetailsViewModel by viewModel()

    private lateinit var binding: FragmentCourseDetailsBinding

    private val onBackPressedCallback: (Int) -> Unit = {
        findNavController().popBackStack()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(viewModel)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding = FragmentCourseDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


    }
}

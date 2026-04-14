package com.sergioozzon.thousandsofcourses.ui.courses

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.hannesdorfmann.adapterdelegates4.AdapterDelegatesManager
import com.hannesdorfmann.adapterdelegates4.AsyncListDifferDelegationAdapter
import com.sergioozzon.thousandsofcourses.base.CommonDiffUtilCallback
import com.sergioozzon.thousandsofcourses.base.Item
import com.sergioozzon.thousandsofcourses.courseItemAdapterDelegate
import com.sergioozzon.thousandsofcourses.feature.courses.R
import com.sergioozzon.thousandsofcourses.feature.courses.databinding.FragmentCoursesBinding
import com.sergioozzon.thousandsofcourses.item.CourseItem
import com.sergioozzon.thousandsofcourses.item.toItem
import com.sergioozzon.thousandsofcourses.itemDecorations.ItemOffsetsDecorator
import org.koin.androidx.viewmodel.ext.android.viewModel

class CoursesFragment : Fragment() {

    companion object {
        fun newInstance() = CoursesFragment()
    }

    private val viewModel: CoursesViewModel by viewModel()

    private lateinit var binding: FragmentCoursesBinding

    private val courseClickCallback: (Int) -> Unit = {
        findNavController().navigate(R.id.CourseDetailsFragment)
    }

    private val courseFavoriteClickCallback: (Int) -> Unit = {
        viewModel.toggleFavorite(it)
    }

    private val coursesAdapter by lazy(LazyThreadSafetyMode.NONE) {
        val delegatesManager = AdapterDelegatesManager<List<Item>>().apply {
            addDelegate(
                CourseItem.VIEW_TYPE, courseItemAdapterDelegate(
                    courseClickCallback, courseFavoriteClickCallback
                )
            )
        }
        AsyncListDifferDelegationAdapter(CommonDiffUtilCallback, delegatesManager)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(viewModel)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding = FragmentCoursesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.courses.observe(viewLifecycleOwner) {
            coursesAdapter.items = it.map { item -> item.toItem() }
        }

        with(binding) {
            with(coursesList) {
                layoutManager = LinearLayoutManager(requireContext())
                adapter = coursesAdapter
                addItemDecoration(ItemOffsetsDecorator())
            }
            sort.setOnClickListener {
                viewModel.sortCoursesByDate()
            }
        }
    }
}

package com.sergioozzon.thousandsofcourses.ui.courses

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sergioozzon.data.GetCoursesUseCase
import com.sergioozzon.domain.courses.CourseDTO
import kotlinx.coroutines.launch

class CoursesViewModel(
    private val getCoursesUseCase: GetCoursesUseCase,
) : ViewModel(), DefaultLifecycleObserver {

    private val _courses: MutableLiveData<List<CourseDTO>> = MutableLiveData()
    val courses: LiveData<List<CourseDTO>> = _courses

    override fun onResume(owner: LifecycleOwner) {

        viewModelScope.launch {
            val data = getCoursesUseCase.invoke()
            data
                .onSuccess {
                    _courses.value = it
                }
                .onFailure {
                    //TODO add error handler
                }
        }
    }


}
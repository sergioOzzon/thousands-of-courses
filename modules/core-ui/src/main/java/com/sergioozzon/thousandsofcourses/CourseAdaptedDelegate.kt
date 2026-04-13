package com.sergioozzon.thousandsofcourses

import androidx.core.view.isVisible
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding
import com.sergioozzon.thousandsofcourses.base.Item
import com.sergioozzon.thousandsofcourses.core.ui.R
import com.sergioozzon.thousandsofcourses.core.ui.databinding.ItemCourseBinding
import com.sergioozzon.thousandsofcourses.extensions.toCourseDateFormat
import com.sergioozzon.thousandsofcourses.item.CourseItem

fun courseItemAdapterDelegate(
    callback: (Int) -> Unit,
    favoriteClickCallback: (Int) -> Unit,
) = adapterDelegateViewBinding<CourseItem, Item, ItemCourseBinding>(
    { layoutInflater, root -> ItemCourseBinding.inflate(layoutInflater, root, false) }) {
    bind {
        with(binding) {
            root.setOnClickListener { callback.invoke(item.id) }

            courseFavoriteIcon.setImageResource(
                if (item.hasLike ?: false) R.drawable.ic_favorite_filled
                else R.drawable.ic_favorite_outline
            )
            courseFavoriteIcon.setColorFilter(
                if (item.hasLike ?: false) getColor(R.color.primary)
                else getColor(R.color.onBackground)
            )

            courseFavoriteToggle.setOnClickListener { favoriteClickCallback(item.id) }

            rating.text = item.rate

            item.startDate?.let {
                courseDate.text = it.toCourseDateFormat()
            } ?: {
                courseDate.isVisible = false
            }

            courseTitle.text = item.title

            courseDescription.text = item.text

            item.price?.let {
                coursePrice.text = getString(R.string.courses_screen_price, it)
            }

            //TODO for test viewing course cover from resources
            courseCover.setImageResource(
                if (bindingAdapterPosition % 3 == 0) {
                    R.drawable.crop_cover_1
                } else if (bindingAdapterPosition % 2 == 0) {
                    R.drawable.crop_cover_2
                } else R.drawable.crop_cover_3
            )
        }
    }
}



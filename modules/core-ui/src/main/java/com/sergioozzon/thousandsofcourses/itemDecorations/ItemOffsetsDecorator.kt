package com.sergioozzon.thousandsofcourses.itemDecorations

import android.content.res.Resources
import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView


class ItemOffsetsDecorator() : RecyclerView.ItemDecoration() {

    private val bottomPadding = 16 * Resources.getSystem().displayMetrics.density

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State,
    ) {
        val adapterPosition = parent.getChildAdapterPosition(view)
        if (adapterPosition < 0) return
        outRect.apply {
            bottom = bottomPadding.toInt()
        }
    }
}
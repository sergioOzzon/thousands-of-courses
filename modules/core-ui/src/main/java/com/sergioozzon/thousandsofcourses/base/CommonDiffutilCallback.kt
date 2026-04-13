package com.sergioozzon.thousandsofcourses.base

import android.annotation.SuppressLint
import androidx.annotation.CallSuper
import androidx.recyclerview.widget.DiffUtil

object CommonDiffUtilCallback : DiffUtil.ItemCallback<Item>() {

    @CallSuper
    override fun areItemsTheSame(oldItem: Item, newItem: Item): Boolean {
        return oldItem.areItemsTheSame(newItem)
    }

    @SuppressLint("DiffUtilEquals")
    @CallSuper
    override fun areContentsTheSame(oldItem: Item, newItem: Item): Boolean {
        return oldItem.areContentsTheSame(newItem)
    }

    @CallSuper
    override fun getChangePayload(oldItem: Item, newItem: Item): Any {
        return oldItem.getChangePayload(newItem)
    }

}
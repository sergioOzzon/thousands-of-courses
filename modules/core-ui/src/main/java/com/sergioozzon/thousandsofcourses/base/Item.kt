package com.sergioozzon.thousandsofcourses.base

import androidx.recyclerview.widget.RecyclerView

/**
 * Generic interface for all items used in [RecyclerView]
 */
interface Item {

    val viewType: Int

    fun <T : Item> areItemsTheSame(newItem: T): Boolean

    fun <T : Item> areContentsTheSame(newItem: T): Boolean

    fun <T : Item> getChangePayload(newItem: T): Any = Unit

}
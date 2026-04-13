package com.sergioozzon.thousandsofcourses.utils

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri

fun openInWeb(context: Context, url: String) {
    try {
        val defaultBrowser =
            Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_BROWSER).apply {
                data = url.toUri()
            }
        context.startActivity(defaultBrowser)
    } catch (t: Throwable) {
        //to do smth
    }
}
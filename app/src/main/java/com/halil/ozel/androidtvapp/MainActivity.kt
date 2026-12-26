package com.halil.ozel.androidtvapp

import android.content.Intent
import androidx.fragment.app.FragmentActivity

/** The first screen. Its layout holds a [BrowseFragment]. */
class MainActivity : FragmentActivity(R.layout.activity_main) {

    /** The search key of the remote control. */
    override fun onSearchRequested(): Boolean {
        startActivity(Intent(this, SearchActivity::class.java))
        return true
    }
}

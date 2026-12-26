package com.halil.ozel.androidtvapp

import androidx.fragment.app.FragmentActivity

class SearchActivity : FragmentActivity(R.layout.activity_search) {

    /** The search key starts listening again. */
    override fun onSearchRequested(): Boolean {
        (supportFragmentManager.findFragmentById(R.id.search) as? SearchFragment)?.startRecognition()
        return true
    }
}

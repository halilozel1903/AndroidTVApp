package com.halil.ozel.androidtvapp

import android.os.Bundle
import android.view.View
import androidx.fragment.app.commit
import androidx.leanback.app.ErrorSupportFragment

/** Says why a movie can't be played, with a button that tries it again. */
class PlaybackErrorFragment : ErrorSupportFragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        imageDrawable = requireContext().getDrawable(androidx.leanback.R.drawable.lb_ic_sad_cloud)
        message = getString(R.string.cannot_play, movie?.title, arguments?.getString(REASON))
        setDefaultBackground(true)
        buttonText = getString(R.string.try_again)
        buttonClickListener = View.OnClickListener {
            parentFragmentManager.commit { replace(android.R.id.content, PlaybackFragment()) }
        }
    }

    companion object {
        private const val REASON = "reason"

        fun create(reason: String) = PlaybackErrorFragment().apply {
            arguments = Bundle().apply { putString(REASON, reason) }
        }
    }
}

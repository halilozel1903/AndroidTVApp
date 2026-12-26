package com.halil.ozel.androidtvapp

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import androidx.leanback.app.BackgroundManager

/** Fills the screen behind the rows with the picture of a movie. */
class Background(private val fragment: Fragment) {
    private val manager = BackgroundManager.getInstance(fragment.requireActivity()).apply {
        if (!isAttached) attach(fragment.requireActivity().window)
        color = Color.BLACK
    }
    private val handler = Handler(Looper.getMainLooper())

    /** Waits a moment, because the focus runs over many cards while a key is held down. */
    fun show(movie: Movie, delayMillis: Long = 300) {
        cancel()
        handler.postDelayed({ manager.setBitmap(darkPicture(movie)) }, delayMillis)
    }

    fun cancel() = handler.removeCallbacksAndMessages(null)

    /** The rows stay readable on a bright picture. */
    private fun darkPicture(movie: Movie): Bitmap {
        val options = BitmapFactory.Options().apply { inMutable = true }
        val picture = BitmapFactory.decodeResource(fragment.resources, movie.picture, options)
        Canvas(picture).drawColor(Color.argb(150, 0, 0, 0))
        return picture
    }
}

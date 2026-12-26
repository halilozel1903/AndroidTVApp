package com.halil.ozel.androidtvapp

import android.content.Context
import android.content.Intent
import android.view.View
import androidx.core.app.ActivityOptionsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.leanback.widget.ImageCardView

class DetailsActivity : FragmentActivity(R.layout.activity_details) {
    companion object {
        const val SHARED_PICTURE = "picture"
    }
}

/** The movie of a screen. Only its id travels in the intent. */
private const val MOVIE_ID = "movie"

fun Intent.withMovie(movie: Movie): Intent = putExtra(MOVIE_ID, movie.id)

val Fragment.movie: Movie?
    get() = MovieCatalog.find(requireActivity().intent.getIntExtra(MOVIE_ID, 0))

fun detailsIntent(context: Context, movie: Movie) = Intent(context, DetailsActivity::class.java).withMovie(movie)

/** Opens the details. The picture of the card flies to its place on the new screen. */
fun Fragment.openDetails(movie: Movie, card: View?) {
    val picture = (card as? ImageCardView)?.mainImageView
    val animation = picture?.let {
        ActivityOptionsCompat.makeSceneTransitionAnimation(requireActivity(), it, DetailsActivity.SHARED_PICTURE)
    }
    startActivity(detailsIntent(requireContext(), movie), animation?.toBundle())
}

package com.halil.ozel.androidtvapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.leanback.app.DetailsSupportFragment
import androidx.leanback.widget.AbstractDetailsDescriptionPresenter
import androidx.leanback.widget.Action
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.ClassPresenterSelector
import androidx.leanback.widget.DetailsOverviewRow
import androidx.leanback.widget.FullWidthDetailsOverviewRowPresenter
import androidx.leanback.widget.FullWidthDetailsOverviewSharedElementHelper
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener

/** The description of a movie, a button that plays it, and a row with other movies. */
class DetailsFragment : DetailsSupportFragment() {
    private lateinit var background: Background

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val movie = movie ?: return requireActivity().finish()

        val overview = DetailsOverviewRow(movie).apply {
            imageDrawable = requireContext().getDrawable(movie.picture)
            actionsAdapter = ArrayObjectAdapter().apply { add(Action(WATCH, getString(R.string.watch))) }
        }
        val related = ListRow(HeaderItem(getString(R.string.more_movies)), moviesAdapter(MovieCatalog.relatedTo(movie)))

        val presenters = ClassPresenterSelector()
            .addClassPresenter(DetailsOverviewRow::class.java, overviewPresenter(movie))
            .addClassPresenter(ListRow::class.java, ListRowPresenter())
        adapter = ArrayObjectAdapter(presenters).apply {
            add(overview)
            add(related)
        }
        onItemViewClickedListener = OnItemViewClickedListener { card, item, _, _ ->
            (item as? Movie)?.let { openDetails(it, card.view) }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        background = Background(this)
        movie?.let { background.show(it, delayMillis = 0) }
    }

    override fun onStop() {
        background.cancel()
        super.onStop()
    }

    private fun overviewPresenter(movie: Movie) = FullWidthDetailsOverviewRowPresenter(DescriptionPresenter()).apply {
        backgroundColor = requireContext().getColor(R.color.brand)
        actionsBackgroundColor = requireContext().getColor(R.color.brand_dark)
        val helper = FullWidthDetailsOverviewSharedElementHelper()
        helper.setSharedElementEnterTransition(requireActivity(), DetailsActivity.SHARED_PICTURE)
        setListener(helper)
        isParticipatingEntranceTransition = true
        setOnActionClickedListener { action ->
            if (action.id == WATCH) {
                startActivity(Intent(requireContext(), PlaybackActivity::class.java).withMovie(movie))
            }
        }
    }

    private class DescriptionPresenter : AbstractDetailsDescriptionPresenter() {
        override fun onBindDescription(viewHolder: ViewHolder, item: Any) {
            val movie = item as Movie
            viewHolder.title.text = movie.title
            viewHolder.subtitle.text = "${movie.year}  ·  ${movie.genre.title}  ·  ${movie.credits}"
            viewHolder.body.text = movie.description
        }
    }

    private companion object {
        const val WATCH = 1L
    }
}

package com.halil.ozel.androidtvapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener
import androidx.leanback.widget.OnItemViewSelectedListener

/** One row of cards for each genre, and a menu with the genres on the left. */
class BrowseFragment : BrowseSupportFragment() {
    private lateinit var background: Background

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.app_name)
        brandColor = requireContext().getColor(R.color.brand)
        searchAffordanceColor = requireContext().getColor(R.color.accent)
        adapter = ArrayObjectAdapter(ListRowPresenter()).apply {
            MovieCatalog.byGenre().forEach { (genre, movies) ->
                add(ListRow(HeaderItem(genre.title), moviesAdapter(movies)))
            }
        }
        onItemViewClickedListener = OnItemViewClickedListener { card, item, _, _ ->
            (item as? Movie)?.let { openDetails(it, card.view) }
        }
        setOnSearchClickedListener { startActivity(Intent(requireContext(), SearchActivity::class.java)) }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        background = Background(this)
        onItemViewSelectedListener = OnItemViewSelectedListener { _, item, _, _ ->
            (item as? Movie)?.let(background::show)
        }
    }

    override fun onStop() {
        background.cancel()
        super.onStop()
    }
}

fun moviesAdapter(movies: List<Movie>) = ArrayObjectAdapter(CardPresenter()).apply { addAll(0, movies) }

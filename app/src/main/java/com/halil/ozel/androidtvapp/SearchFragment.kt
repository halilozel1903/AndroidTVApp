package com.halil.ozel.androidtvapp

import android.os.Bundle
import androidx.leanback.app.SearchSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.ObjectAdapter
import androidx.leanback.widget.OnItemViewClickedListener

/** Finds movies by title, genre or year, with the keyboard or the microphone. */
class SearchFragment : SearchSupportFragment(), SearchSupportFragment.SearchResultProvider {
    private val rows = ArrayObjectAdapter(ListRowPresenter())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setSearchResultProvider(this)
        setOnItemViewClickedListener(
            OnItemViewClickedListener { card, item, _, _ -> (item as? Movie)?.let { openDetails(it, card.view) } }
        )
    }

    override fun getResultsAdapter(): ObjectAdapter = rows

    override fun onQueryTextChange(query: String): Boolean {
        rows.clear()
        val movies = MovieCatalog.search(query)
        if (query.isNotBlank()) {
            val title = if (movies.isEmpty()) getString(R.string.nothing_found, query) else getString(R.string.found)
            rows.add(ListRow(HeaderItem(title), moviesAdapter(movies)))
        }
        return true
    }

    override fun onQueryTextSubmit(query: String): Boolean = onQueryTextChange(query)
}

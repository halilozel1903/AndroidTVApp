package com.halil.ozel.androidtvapp

import android.content.Intent
import androidx.fragment.app.FragmentActivity
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.DetailsOverviewRow
import androidx.leanback.widget.ListRow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w960dp-h540dp-television-xhdpi")
class ScreensTest {
    private inline fun <reified T> FragmentActivity.fragment(id: Int) =
        supportFragmentManager.findFragmentById(id) as T

    @Test
    fun `the home screen has a row for each genre`() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).setup().get()
        val rows = activity.fragment<BrowseFragment>(R.id.main).adapter
        assertEquals(Genre.entries.map { it.title }, (0 until rows.size()).map { (rows.get(it) as ListRow).headerItem.name })
    }

    @Test
    fun `details show the movie of the intent`() {
        val sintel = MovieCatalog.movies.first { it.title == "Sintel" }
        val intent = detailsIntent(RuntimeEnvironment.getApplication(), sintel)
        val activity = Robolectric.buildActivity(DetailsActivity::class.java, intent).setup().get()
        val rows = activity.fragment<DetailsFragment>(R.id.details).adapter
        assertEquals(sintel, (rows.get(0) as DetailsOverviewRow).item)
        assertEquals(MovieCatalog.movies.size - 1, (rows.get(1) as ListRow).adapter.size())
    }

    @Test
    fun `details without a movie close`() {
        val activity = Robolectric.buildActivity(DetailsActivity::class.java, Intent()).setup().get()
        assertTrue(activity.isFinishing)
    }

    @Test
    fun `search shows what it found`() {
        val activity = Robolectric.buildActivity(SearchActivity::class.java).setup().get()
        val fragment = activity.fragment<SearchFragment>(R.id.search)
        fragment.onQueryTextChange("comedy")
        val rows = fragment.resultsAdapter as ArrayObjectAdapter
        assertEquals(3, (rows.get(0) as ListRow).adapter.size())
        fragment.onQueryTextChange("Matrix")
        assertEquals("Nothing found for Matrix", (rows.get(0) as ListRow).headerItem.name)
    }
}

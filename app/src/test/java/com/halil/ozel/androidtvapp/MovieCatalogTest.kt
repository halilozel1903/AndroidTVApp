package com.halil.ozel.androidtvapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MovieCatalogTest {
    private fun titles(movies: List<Movie>) = movies.map { it.title }

    @Test
    fun `every movie has its own id and a secure link`() {
        assertEquals(MovieCatalog.movies.size, MovieCatalog.movies.distinctBy { it.id }.size)
        assertTrue(MovieCatalog.movies.all { it.videoUrl.startsWith("https://") && "CC BY" in it.credits })
    }

    @Test
    fun `every movie is in one row`() {
        val rows = MovieCatalog.byGenre()
        assertEquals(Genre.entries.toSet(), rows.keys)
        assertEquals(MovieCatalog.movies.size, rows.values.sumOf { it.size })
    }

    @Test
    fun `related movies start with the same genre and leave out the movie itself`() {
        val sintel = MovieCatalog.movies.first { it.title == "Sintel" }
        val related = MovieCatalog.relatedTo(sintel)
        assertEquals(listOf("Coffee Run", "Hero"), titles(related).take(2))
        assertEquals(MovieCatalog.movies.size - 1, related.size)
    }

    @Test
    fun `search looks at title, genre and year`() {
        assertEquals(listOf("Sintel"), titles(MovieCatalog.search(" sin ")))
        assertEquals(3, MovieCatalog.search("comedy").size)
        assertEquals(listOf("Tears of Steel"), titles(MovieCatalog.search("2012")))
        assertEquals(emptyList<Movie>(), MovieCatalog.search("  "))
        assertEquals(emptyList<Movie>(), MovieCatalog.search("Matrix"))
    }
}

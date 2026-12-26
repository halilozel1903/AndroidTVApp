package com.halil.ozel.androidtvapp

import com.halil.ozel.androidtvapp.Genre.ADVENTURE
import com.halil.ozel.androidtvapp.Genre.COMEDY
import com.halil.ozel.androidtvapp.Genre.SCIENCE_FICTION

/** The open movies of the Blender Foundation. A real app would load a list like this from its server. */
object MovieCatalog {
    private const val GOOGLE = "https://storage.googleapis.com/shaka-demo-assets"

    val movies = listOf(
        Movie(
            id = 1,
            title = "Charge",
            year = 2022,
            genre = SCIENCE_FICTION,
            description = "An old man breaks into a battery factory because he needs energy. " +
                "A security robot is waiting for him.",
            picture = R.drawable.charge,
            videoUrl = commons("7/7a", "Charge_-_Blender_Open_Movie-full_movie.webm"),
            credits = "Blender Studio, CC BY 4.0",
        ),
        Movie(
            id = 2,
            title = "Tears of Steel",
            year = 2012,
            genre = SCIENCE_FICTION,
            description = "Warriors and scientists meet at the Oude Kerk in Amsterdam to stage an event from the past. " +
                "It is their last chance to save the world from robots.",
            picture = R.drawable.tears_of_steel,
            videoUrl = "$GOOGLE/tos/dash.mpd",
            credits = "Blender Foundation, CC BY 3.0",
        ),
        Movie(
            id = 3,
            title = "Sintel",
            year = 2010,
            genre = ADVENTURE,
            description = "A young woman crosses mountains and deserts to find the baby dragon she once cared for.",
            picture = R.drawable.sintel,
            videoUrl = "$GOOGLE/sintel/dash.mpd",
            credits = "Blender Foundation, CC BY 3.0",
        ),
        Movie(
            id = 4,
            title = "Coffee Run",
            year = 2020,
            genre = ADVENTURE,
            description = "Powered by caffeine, a young woman runs through the memories of her past relationship.",
            picture = R.drawable.coffee_run,
            videoUrl = commons("3/3f", "Coffee_Run_-_Blender_Open_Movie-full_movie.webm"),
            credits = "Blender Foundation, CC BY 4.0",
        ),
        Movie(
            id = 5,
            title = "Hero",
            year = 2018,
            genre = ADVENTURE,
            description = "A man in the rain, and the reason why he keeps going. " +
                "Drawn by hand in 3D with the Grease Pencil of Blender.",
            picture = R.drawable.hero,
            videoUrl = commons("a/a9", "HERO_-_Blender_Open_Movie-full_movie.webm"),
            credits = "Blender Foundation, CC BY 4.0",
        ),
        Movie(
            id = 6,
            title = "Sprite Fright",
            year = 2021,
            genre = COMEDY,
            description = "Noisy teenagers go camping in a forest. The peaceful mushroom creatures who live there " +
                "don't like it.",
            picture = R.drawable.sprite_fright,
            videoUrl = commons("7/76", "Sprite_Fright_-_Blender_Open_Movie-full_movie.webm"),
            credits = "Blender Studio, CC BY 4.0",
        ),
        Movie(
            id = 7,
            title = "Wing It!",
            year = 2023,
            genre = COMEDY,
            description = "A careful cat and a carefree dog take off in a spaceship that falls apart on the way.",
            picture = R.drawable.wing_it,
            videoUrl = commons("3/38", "WING_IT%21_-_Blender_Open_Movie-full_movie.webm"),
            credits = "Blender Studio, CC BY 4.0",
        ),
        Movie(
            id = 8,
            title = "The Daily Dweebs",
            year = 2017,
            genre = COMEDY,
            description = "One day in the garden with a small and very odd pet.",
            picture = R.drawable.the_daily_dweebs,
            videoUrl = commons("b/b2", "The_Daily_Dweebs_-_Blender_Open_Movie-full_movie.webm"),
            credits = "Blender Foundation, CC BY 4.0",
        ),
    )

    fun find(id: Int): Movie? = movies.find { it.id == id }

    fun byGenre(): Map<Genre, List<Movie>> = movies.groupBy { it.genre }

    /** Movies of the same genre come first. */
    fun relatedTo(movie: Movie): List<Movie> = (movies - movie).sortedByDescending { it.genre == movie.genre }

    fun search(query: String): List<Movie> {
        val text = query.trim()
        if (text.isEmpty()) return emptyList()
        return movies.filter { movie ->
            listOf(movie.title, movie.genre.title, movie.year.toString()).any { it.contains(text, ignoreCase = true) }
        }
    }

    /** The 480p version of a video on Wikimedia Commons. */
    private fun commons(folder: String, file: String) =
        "https://upload.wikimedia.org/wikipedia/commons/transcoded/$folder/$file/$file.480p.vp9.webm"
}

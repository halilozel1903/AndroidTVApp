package com.halil.ozel.androidtvapp

import androidx.annotation.DrawableRes

enum class Genre(val title: String) {
    SCIENCE_FICTION("Science fiction"),
    ADVENTURE("Adventure"),
    COMEDY("Comedy"),
}

data class Movie(
    val id: Int,
    val title: String,
    val year: Int,
    val genre: Genre,
    val description: String,
    @param:DrawableRes val picture: Int,
    val videoUrl: String,
    /** The movies are free to use when their makers are named. */
    val credits: String,
)

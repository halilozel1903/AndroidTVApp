package com.halil.ozel.androidtvapp

import android.view.ViewGroup
import android.widget.ImageView
import androidx.leanback.widget.ImageCardView
import androidx.leanback.widget.Presenter

/** Makes the cards of a row, like the adapter of a RecyclerView. */
class CardPresenter : Presenter() {

    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {
        val card = ImageCardView(parent.context).apply {
            isFocusable = true
            isFocusableInTouchMode = true
            setMainImageScaleType(ImageView.ScaleType.CENTER_CROP)
            val width = resources.getDimensionPixelSize(R.dimen.card_width)
            val height = resources.getDimensionPixelSize(R.dimen.card_height)
            setMainImageDimensions(width, height)
        }
        return ViewHolder(card)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, item: Any?) {
        val movie = item as Movie
        with(viewHolder.view as ImageCardView) {
            titleText = movie.title
            contentText = "${movie.year}"
            setMainImage(context.getDrawable(movie.picture), true)
        }
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) {
        // Lets go of the picture while the card is off the screen.
        (viewHolder.view as ImageCardView).mainImage = null
    }
}

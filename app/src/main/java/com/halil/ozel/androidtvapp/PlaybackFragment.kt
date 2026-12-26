package com.halil.ozel.androidtvapp

import android.content.Context
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import androidx.annotation.OptIn
import androidx.leanback.app.VideoSupportFragment
import androidx.leanback.app.VideoSupportFragmentGlueHost
import androidx.leanback.media.PlaybackTransportControlGlue
import androidx.leanback.widget.Action
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.PlaybackControlsRow.FastForwardAction
import androidx.leanback.widget.PlaybackControlsRow.RewindAction
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.leanback.LeanbackPlayerAdapter

/** Plays a movie. Leanback draws the controls and Media3 plays the video. */
@OptIn(UnstableApi::class)
class PlaybackFragment : VideoSupportFragment() {
    private var player: ExoPlayer? = null

    /** The player only exists while the screen is visible, so another app can use the decoder. */
    private var position = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        position = savedInstanceState?.getLong(POSITION) ?: 0
        if (movie == null) requireActivity().finish()
    }

    override fun onStart() {
        super.onStart()
        val movie = movie ?: return
        // Wikimedia answers only apps that say who they are.
        val http = DefaultHttpDataSource.Factory().setUserAgent(USER_AGENT)
        val player = ExoPlayer.Builder(requireContext())
            .setRenderersFactory(DefaultRenderersFactory(requireContext()).setEnableDecoderFallback(true))
            .setMediaSourceFactory(DefaultMediaSourceFactory(http))
            .setSeekBackIncrementMs(SEEK_STEP)
            .setSeekForwardIncrementMs(SEEK_STEP)
            .setHandleAudioBecomingNoisy(true)
            .build()
        player.addListener(object : Player.Listener {
            override fun onPlayerError(error: PlaybackException) = showError(error)

            override fun onPlaybackStateChanged(state: Int) {
                if (state == Player.STATE_ENDED) requireActivity().finish()
            }
        })
        Controls(requireContext(), player).apply {
            host = VideoSupportFragmentGlueHost(this@PlaybackFragment)
            title = movie.title
            subtitle = movie.credits
            isSeekEnabled = true
        }
        player.setMediaItem(MediaItem.fromUri(movie.videoUrl), position)
        player.prepare()
        player.play()
        this.player = player
        view?.keepScreenOn = true
    }

    override fun onStop() {
        player?.let {
            // After an error or at the end the position would be wrong for the next start.
            position = if (it.playbackState == Player.STATE_ENDED) 0 else it.currentPosition
            it.release()
        }
        player = null
        super.onStop()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putLong(POSITION, player?.currentPosition ?: position)
    }

    private fun showError(error: PlaybackException) {
        parentFragmentManager.beginTransaction()
            .replace(android.R.id.content, PlaybackErrorFragment.create(error.errorCodeName))
            .commitAllowingStateLoss()
    }

    /** Adds the buttons that jump back and forward. */
    private class Controls(context: Context, private val player: Player) :
        PlaybackTransportControlGlue<LeanbackPlayerAdapter>(context, LeanbackPlayerAdapter(context, player, UPDATE_MS)) {

        private val rewind = RewindAction(context)
        private val forward = FastForwardAction(context)

        override fun onCreatePrimaryActions(adapter: ArrayObjectAdapter) {
            adapter.add(rewind)
            super.onCreatePrimaryActions(adapter)
            adapter.add(forward)
        }

        override fun onActionClicked(action: Action) {
            when (action) {
                rewind -> player.seekBack()
                forward -> player.seekForward()
                else -> super.onActionClicked(action)
            }
        }

        override fun onKey(v: View?, keyCode: Int, event: KeyEvent): Boolean {
            if (event.action == KeyEvent.ACTION_DOWN) {
                when (keyCode) {
                    KeyEvent.KEYCODE_MEDIA_REWIND -> return true.also { player.seekBack() }
                    KeyEvent.KEYCODE_MEDIA_FAST_FORWARD -> return true.also { player.seekForward() }
                }
            }
            return super.onKey(v, keyCode, event)
        }
    }

    private companion object {
        const val POSITION = "position"
        const val SEEK_STEP = 10_000L
        const val UPDATE_MS = 250
        const val USER_AGENT = "AndroidTVApp/2.0 (https://github.com/halilozel1903/AndroidTVApp)"
    }
}

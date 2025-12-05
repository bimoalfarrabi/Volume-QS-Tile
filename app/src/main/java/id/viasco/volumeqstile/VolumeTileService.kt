package id.viasco.volumeqstile

import android.content.Context
import android.media.AudioManager
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class VolumeTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        // Update the tile state when it becomes visible
        val tile = qsTile
        if (tile != null) {
            tile.state = Tile.STATE_INACTIVE
            tile.label = getString(R.string.tile_label)
            tile.updateTile()
        }
    }

    override fun onClick() {
        super.onClick()
        // Get AudioManager to control volume
        val audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
        
        // Show the volume slider UI without changing the volume
        // FLAG_SHOW_UI: Show the UI
        // ADJUST_SAME: Don't change the volume level
        audioManager.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_SAME, AudioManager.FLAG_SHOW_UI)
        
        // Ensure tile stays inactive (as it's just a button trigger)
        val tile = qsTile
        if (tile != null) {
            tile.state = Tile.STATE_INACTIVE
            tile.updateTile()
        }
    }
}

package com.aton.hiresplayer

import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.aton.hiresplayer.databinding.ActivityMainBinding

/**
 * Pantalla inicial del reproductor local Hi-Res.
 * Preparada para extender con biblioteca, EQ y salida DAC USB.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var player: ExoPlayer

    private val pickAudio = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            contentResolver.takePersistableUriPermission(
                it,
                android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            loadAndPrepare(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        player = ExoPlayer.Builder(this).build()

        binding.btnSelectFile.setOnClickListener {
            pickAudio.launch(arrayOf("audio/*"))
        }

        binding.btnPlay.setOnClickListener {
            player.playWhenReady = true
            player.play()
        }

        binding.btnPause.setOnClickListener {
            player.pause()
        }

        binding.btnStop.setOnClickListener {
            player.stop()
        }
    }

    private fun loadAndPrepare(uri: Uri) {
        val mediaItem = MediaItem.fromUri(uri)
        player.setMediaItem(mediaItem)
        player.prepare()

        val fileName = queryDisplayName(uri)
        binding.tvFileName.text = fileName ?: getString(R.string.unknown_file)
        binding.tvFormat.text = detectFormat(fileName)
    }

    private fun queryDisplayName(uri: Uri): String? {
        contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            val nameIndex = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
            if (nameIndex != -1 && cursor.moveToFirst()) {
                return cursor.getString(nameIndex)
            }
        }
        return null
    }

    private fun detectFormat(fileName: String?): String {
        val ext = fileName?.substringAfterLast('.', "")?.lowercase() ?: return getString(R.string.format_unknown)
        return when (ext) {
            "flac" -> "FLAC"
            "wav" -> "WAV"
            "mp3" -> "MP3"
            "aac", "m4a" -> "AAC/M4A"
            else -> getString(R.string.format_unknown)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        player.release()
    }
}

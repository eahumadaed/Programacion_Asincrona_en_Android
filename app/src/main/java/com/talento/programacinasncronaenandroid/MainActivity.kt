package com.talento.programacinasncronaenandroid

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var buttonStartDownload: Button
    private lateinit var progressBarDownload: ProgressBar
    private lateinit var textViewProgress: TextView
    private lateinit var textViewResult: TextView

    private var downloadThread: Thread? = null
    @Volatile
    private var isDownloading = false

    private val uiHandler = Handler(Looper.getMainLooper()) { message ->
        when (message.what) {
            MSG_PROGRESS -> {
                val progress = message.arg1
                progressBarDownload.progress = progress
                textViewProgress.text = getString(R.string.downloading_progress, progress)
                Log.d(TAG, "Progreso actualizado: $progress%")
                true
            }

            MSG_COMPLETED -> {
                textViewResult.visibility = View.VISIBLE
                buttonStartDownload.isEnabled = true
                isDownloading = false
                Log.d(TAG, "Descarga completada correctamente")
                true
            }

            else -> false
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        buttonStartDownload = findViewById(R.id.buttonStartDownload)
        progressBarDownload = findViewById(R.id.progressBarDownload)
        textViewProgress = findViewById(R.id.textViewProgress)
        textViewResult = findViewById(R.id.textViewResult)

        buttonStartDownload.setOnClickListener {
            if (!isDownloading) {
                startDownloadSimulation()
            }
        }
    }

    private fun startDownloadSimulation() {
        isDownloading = true
        buttonStartDownload.isEnabled = false
        textViewResult.visibility = View.GONE
        progressBarDownload.progress = 0
        textViewProgress.text = getString(R.string.downloading_progress, 0)
        Log.d(TAG, "Inicio de descarga simulada")

        downloadThread = Thread {
            for (progress in 0..100 step 10) {
                if (Thread.currentThread().isInterrupted) {
                    Log.d(TAG, "Descarga interrumpida por ciclo de vida")
                    return@Thread
                }
                uiHandler.obtainMessage(MSG_PROGRESS, progress, 0).sendToTarget()
                if (progress < 100) {
                    Thread.sleep(1000)
                }
            }
            uiHandler.sendEmptyMessage(MSG_COMPLETED)
        }.also { thread ->
            thread.start()
        }
    }

    override fun onDestroy() {
        downloadThread?.interrupt()
        uiHandler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    companion object {
        private const val TAG = "AsyncDownloadApp"
        private const val MSG_PROGRESS = 1
        private const val MSG_COMPLETED = 2
    }
}

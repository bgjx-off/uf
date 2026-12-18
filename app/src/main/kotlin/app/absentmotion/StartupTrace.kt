package app.absentmotion

import android.content.Context
import android.os.Looper
import android.os.SystemClock
import android.util.Log
import java.io.File

/**
 * Records how far start-up got. If the first frame is not drawn within [LIMIT_MS] (a blank grey screen),
 * a report with the steps reached and the main thread's stack is written to
 * Android/data/<package>/files/startup-report.txt so the cause can be found without a computer.
 */
internal object StartupTrace {
    private const val LIMIT_MS = 8_000L
    private val begun = SystemClock.elapsedRealtime()
    private val steps = java.util.Collections.synchronizedList(ArrayList<String>())
    @Volatile private var drawn = false

    fun step(name: String) {
        steps += "+${SystemClock.elapsedRealtime() - begun} ms  $name"
        Log.i("AMStart", name)
    }

    fun drawn() {
        drawn = true
        step("first frame drawn")
    }

    fun watch(context: Context) {
        val app = context.applicationContext
        Thread({
            runCatching {
                Thread.sleep(LIMIT_MS)
                if (drawn) return@runCatching
                val main = Looper.getMainLooper().thread
                val report = buildString {
                    appendLine("Start-up did not draw within ${LIMIT_MS / 1000} s")
                    appendLine("Android ${android.os.Build.VERSION.RELEASE} (API ${android.os.Build.VERSION.SDK_INT}), ${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL}")
                    appendLine("ABIs: ${android.os.Build.SUPPORTED_ABIS.joinToString()}")
                    appendLine("Flavor: ${BuildConfig.FLAVOR}")
                    appendLine()
                    appendLine("Steps reached:")
                    synchronized(steps) { steps.forEach(::appendLine) }
                    appendLine()
                    appendLine("Main thread (${main.state}):")
                    main.stackTrace.forEach { appendLine("    at $it") }
                }
                Log.e("AMStart", report)
                val folder = app.getExternalFilesDir(null) ?: app.filesDir
                File(folder, "startup-report.txt").writeText(report)
            }
        }, "am-start-watch").apply { isDaemon = true }.start()
    }
}

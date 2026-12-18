package app.absentmotion.ui.editor.effects

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context

/** Copies plain text using Android's supported clipboard API. */
internal fun copyPlainTextToClipboard(context: Context, text: String, label: String = "Text") {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        ?: return
    clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
}

package com.hearing.clipper

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context

/**
 * @Author: liujiadong@bytedance.com
 * @Date: 2024/7/17
 */
object ClipboardUtil {

    fun set(context: Context?, content: String) = runCatching {
        val clipboardManager = context?.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboardManager?.setPrimaryClip(ClipData.newPlainText("Hearing", content))
    }

    fun get(context: Context?): String = runCatching {
        val clipboardManager = context?.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        val clipData = clipboardManager?.primaryClip
        clipData?.getItemAt(0)?.text.toString()
    }.getOrDefault("")
}

package com.hearing.clipper

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val contentTv by lazy { findViewById<TextView>(R.id.content_tv) }

    @SuppressLint("[ByDesign2.5]AddPermissionForDynamicReceiver")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        contentTv.setOnClickListener {
            ClipboardUtil.set(this, contentTv.text.toString())
            Toast.makeText(this, "Copied", Toast.LENGTH_SHORT).show()
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(
                GetClipperReceiver(),
                IntentFilter("com.hearing.clipper.get"),
                Context.RECEIVER_EXPORTED
            )
            registerReceiver(
                SetClipperReceiver(),
                IntentFilter("com.hearing.clipper.set"),
                Context.RECEIVER_EXPORTED
            )
        }
    }

    inner class SetClipperReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val text = intent?.getStringExtra("text") ?: ""
            contentTv.text = text
            ClipboardUtil.set(context, text)
            Log.i("clipper", "text: $text")
        }
    }

    inner class GetClipperReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val text = ClipboardUtil.get(context)
            contentTv.text = text
            intent?.getStringExtra("tag")?.let {
                Log.i(it, "clipper: $text")
            }
        }
    }
}

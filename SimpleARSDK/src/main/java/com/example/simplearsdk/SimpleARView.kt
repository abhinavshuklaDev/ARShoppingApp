package com.example.simplearsdk

import android.content.Context
import android.util.AttributeSet
import android.widget.FrameLayout

class SimpleARView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    private val arSurfaceView = ARSurfaceView(context, attrs)

    init {
        addView(arSurfaceView)
    }

    fun start() {
        arSurfaceView.onResume()
    }

    fun stop() {
        arSurfaceView.onPause()
    }
}

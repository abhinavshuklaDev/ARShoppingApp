package com.example.simplearsdk

import android.content.Context
import android.graphics.SurfaceTexture
import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.util.AttributeSet
import android.view.Surface
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.media3.transformer.AssetLoader
import com.google.android.filament.Engine
import com.google.android.filament.EntityManager
import java.util.concurrent.Executors
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class ARSurfaceView(context: Context, attrs: AttributeSet?) : GLSurfaceView(context, attrs), GLSurfaceView.Renderer {

    private val cameraExecutor = Executors.newSingleThreadExecutor()
    private lateinit var cameraProvider: ProcessCameraProvider

    init {
        setEGLContextClientVersion(2)
        setRenderer(this)
        preserveEGLContextOnPause = true
    }

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES20.glClearColor(0f, 0f, 0f, 1f) // Black background
        setupCamera()
    }

    override fun onDrawFrame(gl: GL10?) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT or GLES20.GL_DEPTH_BUFFER_BIT)
        draw3DModel()
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES20.glViewport(0, 0, width, height)
        post { setupCamera() }
    }

    private fun setupCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
        cameraProviderFuture.addListener({
            cameraProvider = cameraProviderFuture.get()
            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider { request -> request.provideSurface(surface, cameraExecutor, {}) }
            }
            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
            cameraProvider.bindToLifecycle(context as LifecycleOwner, cameraSelector, preview)
        }, ContextCompat.getMainExecutor(context))
    }

        private fun draw3DModel() {
            val engine = Engine.create()
            val renderer = engine.createRenderer()
            val scene = engine.createScene()

            val assetLoader = AssetLoader.SUPPORTED_OUTPUT_TYPE_DECODED
            val resourceLoader = ResourceLoader(engine)

        val model = assetLoader.loadModel("model.glb") // Load 3D model
        scene.addEntity(model.root)

        renderer.render(scene)
    }

}

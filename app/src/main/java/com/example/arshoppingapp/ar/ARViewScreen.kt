package com.example.arshoppingapp.ar

import android.net.Uri
import android.view.View
import android.widget.FrameLayout
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView
import com.google.ar.sceneform.AnchorNode
import com.google.ar.sceneform.rendering.ModelRenderable
import com.google.ar.sceneform.ux.ArFragment
import com.google.ar.sceneform.ux.TransformableNode

@Composable
fun ARViewScreen(modelUrl: String) {
    AndroidView(factory = { context ->
        val frameLayout = FrameLayout(context).apply { id = View.generateViewId() }
        val arFragment = ArFragment()
        // Ensure ARFragment is attached before accessing its properties
        frameLayout.post {
            arFragment.setOnTapArPlaneListener { hitResult, _, _ ->
                val anchor = hitResult.createAnchor()
                ModelRenderable.builder()
                    .setSource(context, Uri.parse(modelUrl))
                    .build()
                    .thenAccept { model ->
                        val anchorNode = AnchorNode(anchor)
                        val node = TransformableNode(arFragment.transformationSystem)
                        node.setParent(anchorNode)
                        node.renderable = model
                        arFragment.arSceneView.scene.addChild(anchorNode)
                    }
            }
        }
        frameLayout
    })
}


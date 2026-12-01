package com.example.openglcompose

import android.opengl.GLSurfaceView
import android.content.Context
import android.graphics.SurfaceTexture
import javax.microedition.khronos.egl.EGLConfig
import android.opengl.GLES20
import android.util.Log
import freemap.openglwrapper.GLMatrix
import javax.microedition.khronos.opengles.GL10
import freemap.openglwrapper.GPUInterface
import java.io.IOException
import java.nio.FloatBuffer

class OpenGLView(ctx: Context) : GLSurfaceView(ctx), GLSurfaceView.Renderer {
    init {
        setEGLContextClientVersion(2)
        setRenderer(this)
    }

    val primitives = mutableListOf<Primitive>()

    val gpu = GPUInterface("default")

    // Create a variable to hold the view matrix
    var viewMatrix = GLMatrix()

    // Create a variable to hold the projection matrix
    val projectionMatrix = GLMatrix()

    var refAVertex = -1
    var refUColour = -1


    // We initialise the OpenGL view here
    override fun onSurfaceCreated(unused: GL10, config: EGLConfig) {
        try {
            // Set the background colour (red=0, green=0, blue=0, alpha=1)
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f)

            // Enable depth testing - will cause nearer 3D objects to automatically
            // be drawn over further objects
            GLES20.glClearDepthf(1.0f)
            GLES20.glEnable(GLES20.GL_DEPTH_TEST)

            // Compile and link the shaders

            val success = gpu.loadShaders(context.assets, "vertex.glsl", "fragment.glsl")
            // Define the vertices we want to draw, and make a buffer from them

            Log.d("opengl-compose", "Success loading shaders? $success")

            refAVertex = gpu.getAttribLocation("aVertex")
            refUColour = gpu.getUniformLocation("uColour")

           // primitives.add(Triangle(0f, 0f, -3f, floatArrayOf(0.0f, 0.0f, 1.0f, 1.0f)))
           // primitives.add(Square(-0.2f, 0f, -4f, floatArrayOf(1f, 1f, 0f, 1f)))
           // primitives.add(Cube(2f, 0f, -6f, floatArrayOf(1f, 0f, 0f, 1f)))

        } catch (e: IOException) {
            Log.e("opengl-compose", e.stackTraceToString())
        }
        Log.d("opengl-compose", "onSurfaceCreated() complete")
    }

    // We draw our shapes here
    override fun onDrawFrame(unused: GL10) {
       // Log.d("CUSTOM_COMPOSE", "onDrawFrame()")
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT or GLES20.GL_DEPTH_BUFFER_BIT)

        // Check we have a valid shader program and buffer

        // Reset the view matrix to the identity matrix
        viewMatrix.setAsIdentityMatrix()

        // TODO correct sensor matrix


        gpu.select()

        val refUView = gpu.getUniformLocation("uViewMtx")
        val refUProj = gpu.getUniformLocation("uProjMtx")


        gpu.sendMatrix(refUView, viewMatrix)
        gpu.sendMatrix(refUProj, projectionMatrix)


        // Render each primitive (TODO)
        primitives.forEach {
            it.render(gpu, refAVertex, refUColour)
        }
    }


    // Used if the screen is resized
    override fun onSurfaceChanged(unused: GL10, w: Int, h: Int) {
        GLES20.glViewport(0, 0, w, h)
        val hfov = 60.0f
        val aspect: Float = w.toFloat() / h
        projectionMatrix.setProjectionMatrix(hfov, aspect, 0.001f, 100f)
    }
}
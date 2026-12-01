package com.example.openglcompose

import freemap.openglwrapper.OpenGLUtils
import java.nio.FloatBuffer
import java.nio.ShortBuffer

class TrianglePrimitive(vtx: XYZ, colour: FloatArray) : Primitive(vtx,colour){
    override val buffer: FloatBuffer
    override val indexBuffer: ShortBuffer

    init {
        val (x,y,z) = vtx

        buffer = OpenGLUtils.makeFloatBuffer(floatArrayOf(
            vtx.x, y, z,
            x+0.5f, y, z,
            x+0.5f, y+0.5f, z,
        ))

        indexBuffer = OpenGLUtils.makeShortBuffer(shortArrayOf(
            0,1,2
        ))
    }

    override fun toString() = "Triangle at ${vtx.x} ${vtx.y} ${vtx.z}, colour ${colour.contentToString()}"
}
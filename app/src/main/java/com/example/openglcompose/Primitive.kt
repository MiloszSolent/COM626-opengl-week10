package com.example.openglcompose

import android.util.Log
import freemap.openglwrapper.GPUInterface
import java.nio.FloatBuffer
import java.nio.ShortBuffer

data class XYZ (var x: Float, var y: Float, var z: Float) {
    override fun toString() = "(x: $x, y: $y, z: $z)"
}

abstract class Primitive(val vtx: XYZ, val colour: FloatArray) {
    abstract val buffer: FloatBuffer
    abstract val indexBuffer: ShortBuffer

    fun render(gpu: GPUInterface, refAVertex: Int, refUColour: Int) {
        gpu.setUniform4FloatArray(refUColour, colour)
        gpu.drawIndexedBufferedData(buffer, indexBuffer, 0, refAVertex)
    }

    override fun toString() = "${vtx.x} ${vtx.y} ${vtx.z}"

}
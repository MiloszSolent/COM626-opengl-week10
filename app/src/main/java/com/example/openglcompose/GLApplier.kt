package com.example.openglcompose

import androidx.compose.runtime.AbstractApplier
import androidx.compose.runtime.mutableStateListOf

class GLApplier (root: Node) : AbstractApplier<Node>(root) {
    val primitiveList = mutableStateListOf<Primitive>()

    override fun insertTopDown(index: Int, instance: Node) {
        current.children.add(index, instance)
    }

    override fun insertBottomUp(index: Int, instance: Node) {
        // using top-down insertion here, not bottom-up, so leave blank
    }

    override fun remove(index: Int, count: Int) {
        current.children.remove(index, count)
    }

    override fun move(from: Int, to: Int, count: Int) {
        current.children.move(from, to, count)
    }

    override fun onClear() {
        current.children.clear()
    }

    override fun onEndChanges() {
        android.util.Log.d("GLCOMPOSEAPP", "onEndChanges()")
        val primitives = root.getNodes().filterIsInstance<PrimitiveNode>().mapNotNull { it.primitive }

        primitiveList.clear()
        primitiveList.addAll(primitives)
    }
}

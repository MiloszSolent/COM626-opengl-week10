package com.example.openglcompose

open class Node() {
    val children = mutableListOf<Node>()

    fun getNodes() : List<Node> {
        val primitiveList = mutableListOf<Node>()

        children.forEach {
            primitiveList.add(it)
            primitiveList += it.getNodes()
        }
        return primitiveList
    }
}
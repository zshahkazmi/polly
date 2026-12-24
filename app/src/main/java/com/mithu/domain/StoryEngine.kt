package com.mithu.domain

/**
 * Runs a tale scene by scene. Pure logic, no Android, no network — the
 * same engine the web demo mirrors in JavaScript, so both tell the tale
 * identically. The engine only ever moves along authored edges; it cannot
 * invent a scene or skip a choice.
 */
class StoryEngine(private val tale: Tale) {

    var current: Scene = tale.scene(tale.startSceneId)
        private set

    /** Scene ids visited, in order — the path the listener chose. */
    private val _path = mutableListOf(current.id)
    val path: List<String> get() = _path.toList()

    val finished: Boolean get() = current.isEnding

    /**
     * Advance past a non-branching scene.
     * Returns the new scene, or null if the tale already ended.
     * Throws if the current scene needs a choice — the listener must pick.
     */
    fun advance(): Scene? {
        check(!current.isBranch) { "Scene '${current.id}' needs a choice, not advance()" }
        val nextId = current.next ?: return null
        return moveTo(nextId)
    }

    /**
     * Take a choice by index at a branching scene.
     * Throws on a non-branching scene or an out-of-range index.
     */
    fun choose(index: Int): Scene {
        check(current.isBranch) { "Scene '${current.id}' has no choices" }
        require(index in current.choices.indices) {
            "Choice $index out of range 0..${current.choices.lastIndex}"
        }
        return moveTo(current.choices[index].leadsTo)
    }

    /** Restart the same tale from its first scene. */
    fun restart(): Scene {
        _path.clear()
        return moveTo(tale.startSceneId)
    }

    private fun moveTo(id: String): Scene {
        current = tale.scene(id)
        _path += id
        return current
    }
}

package com.mithu.platform

import com.pico.spatial.core.math.Vector3
import com.mithu.domain.Prop

/**
 * Room layout for Mithu's perch scene, in metres relative to the window
 * centre. Mithu sits centre-left on his perch; story props stand in an
 * arc around him so the tale literally builds the room; choice orbs float
 * low in front where the listener can reach/point at them.
 *
 * Pure math (no SDK calls beyond Vector3) so positions are unit-testable.
 */
object SpatialIntegration {

    /** Mithu's body centre on the perch. */
    fun mithuPosition(): Vector3 = Vector3(-0.45f, 0.05f, 0f)

    /** Perch bar under Mithu. */
    fun perchPosition(): Vector3 = Vector3(-0.45f, -0.28f, 0f)

    /** Where each story prop stands when its scene is narrated. */
    fun propPosition(prop: Prop): Vector3 = when (prop) {
        Prop.PERCH -> perchPosition()
        Prop.BANYAN -> Vector3(0.75f, 0.10f, -0.15f)
        Prop.MOON -> Vector3(0.55f, 0.55f, -0.30f)
        Prop.RIVER -> Vector3(0.15f, -0.55f, 0.05f)
        Prop.LANTERN -> Vector3(0.95f, -0.25f, 0.10f)
        Prop.WELL -> Vector3(0.45f, -0.40f, 0.05f)
        Prop.KITE -> Vector3(-0.05f, 0.60f, -0.20f)
        Prop.MANGO_TREE -> Vector3(0.80f, 0.05f, -0.10f)
        Prop.TRAIN -> Vector3(0.30f, -0.45f, -0.25f)
        Prop.COURTYARD -> Vector3(0.10f, -0.60f, -0.10f)
    }

    /** Choice orbs: evenly spaced low arc in front of the listener. */
    fun choicePositions(count: Int): List<Vector3> {
        require(count >= 0) { "choice count cannot be negative" }
        if (count == 0) return emptyList()
        val spacing = 0.45f
        val startX = -spacing * (count - 1) / 2f
        return (0 until count).map { i -> Vector3(startX + i * spacing, -0.75f, 0.25f) }
    }
}

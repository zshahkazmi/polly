package com.mithu.content

import androidx.compose.runtime.Composable
import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.core.ecs.ModelEntity
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.ecs.resource.MeshResource
import com.pico.spatial.core.ecs.resource.PhysicallyBasedMaterial
import com.pico.spatial.core.math.Color4
import com.pico.spatial.core.math.Vector3
import com.pico.spatial.ui.foundation.content.SpatialView
import com.mithu.domain.Prop
import com.mithu.domain.Scene
import com.mithu.domain.Tales
import com.mithu.platform.SpatialIntegration

/**
 * Spatial rendering of Mithu's perch.
 *
 * A SpatialView hosts the 3D scene inside the default window. On init we
 * build a root Entity and add:
 *  - Mithu himself: a procedural parrot (green body, head, red beak, tail)
 *    until the Tripo 3D model replaces the placeholder meshes. The
 *    placeholder is labelled as such in the README — it is not presented
 *    as the final model.
 *  - His perch bar.
 *  - One entity per prop of the opening scene (tree, moon, river...), so
 *    the room already looks like the tale before a word is spoken.
 *  - Choice orbs when the opening scene branches.
 *
 * Scene changes rebuild the prop entities from the authored tale graph;
 * nothing is rendered that the story engine did not ask for.
 */
@Composable
fun MithuScene(opening: Scene = Tales.all.first().scene(Tales.all.first().startSceneId)) {
    SpatialView(
        initial = { content, _ ->
            val root = Entity().apply { setName("MithuPerch") }
            content.addEntity(root)

            root.addChild(perch())
            mithu().forEach { root.addChild(it) }

            for (prop in opening.props) {
                root.addChild(propEntity(prop))
            }

            val orbPositions = SpatialIntegration.choicePositions(opening.choices.size)
            opening.choices.forEachIndexed { index, choice ->
                val orb = ModelEntity(
                    mesh = MeshResource.createSphere(0.09f),
                    material = PhysicallyBasedMaterial.create().apply {
                        setBaseColor(Color4(0.98f, 0.75f, 0.20f, 1f))
                    },
                ).apply { setName("Choice-${choice.label}") }
                orb.components[TransformComponent::class.java]?.setPosition(orbPositions[index])
                root.addChild(orb)
            }
        },
    )
}

/**
 * Procedural placeholder parrot: body, head, beak, tail, wing.
 * TODO(teammate): replace with the Tripo-generated rigged model when the
 * Pilot-perk credits land; keep entity names so animation code survives.
 */
private fun mithu(): List<ModelEntity> {
    val base = SpatialIntegration.mithuPosition()
    val green = Color4(0.15f, 0.65f, 0.30f, 1f)
    val lightGreen = Color4(0.45f, 0.85f, 0.40f, 1f)
    val red = Color4(0.85f, 0.20f, 0.18f, 1f)
    val teal = Color4(0.10f, 0.55f, 0.60f, 1f)

    fun part(
        name: String,
        mesh: MeshResource,
        color: Color4,
        offset: Vector3,
    ): ModelEntity = ModelEntity(
        mesh = mesh,
        material = PhysicallyBasedMaterial.create().apply { setBaseColor(color) },
    ).apply {
        setName(name)
        components[TransformComponent::class.java]?.setPosition(
            Vector3(base.x + offset.x, base.y + offset.y, base.z + offset.z),
        )
    }

    return listOf(
        part("Mithu-Body", MeshResource.createSphere(0.16f), green, Vector3(0f, 0f, 0f)),
        part("Mithu-Belly", MeshResource.createSphere(0.11f), lightGreen, Vector3(0.05f, -0.05f, 0.08f)),
        part("Mithu-Head", MeshResource.createSphere(0.11f), green, Vector3(0.06f, 0.20f, 0.02f)),
        part(
            "Mithu-Beak",
            MeshResource.createBox(size = Vector3(0.10f, 0.05f, 0.06f), cornerRadius = 0.02f),
            red,
            Vector3(0.17f, 0.18f, 0.02f),
        ),
        part(
            "Mithu-Tail",
            MeshResource.createBox(size = Vector3(0.30f, 0.04f, 0.08f), cornerRadius = 0.02f),
            teal,
            Vector3(-0.22f, -0.14f, 0f),
        ),
        part(
            "Mithu-Wing",
            MeshResource.createBox(size = Vector3(0.20f, 0.26f, 0.03f), cornerRadius = 0.03f),
            teal,
            Vector3(-0.04f, 0.02f, 0.14f),
        ),
    )
}

private fun perch(): ModelEntity = ModelEntity(
    mesh = MeshResource.createBox(size = Vector3(0.55f, 0.05f, 0.05f), cornerRadius = 0.02f),
    material = PhysicallyBasedMaterial.create().apply {
        setBaseColor(Color4(0.45f, 0.30f, 0.16f, 1f))
    },
).apply {
    setName("Perch")
    components[TransformComponent::class.java]?.setPosition(SpatialIntegration.perchPosition())
}

/** One placeholder mesh per prop, coloured so scenes read at a glance. */
private fun propEntity(prop: Prop): ModelEntity {
    val (mesh, color) = when (prop) {
        Prop.PERCH -> MeshResource.createBox(Vector3(0.55f, 0.05f, 0.05f), 0.02f) to
            Color4(0.45f, 0.30f, 0.16f, 1f)
        Prop.BANYAN, Prop.MANGO_TREE -> MeshResource.createSphere(0.30f) to
            Color4(0.12f, 0.45f, 0.22f, 1f)
        Prop.MOON -> MeshResource.createSphere(0.16f) to Color4(0.98f, 0.95f, 0.80f, 1f)
        Prop.RIVER -> MeshResource.createBox(Vector3(1.10f, 0.04f, 0.30f), 0.02f) to
            Color4(0.15f, 0.45f, 0.85f, 1f)
        Prop.LANTERN -> MeshResource.createSphere(0.09f) to Color4(1.0f, 0.70f, 0.25f, 1f)
        Prop.WELL -> MeshResource.createBox(Vector3(0.34f, 0.30f, 0.34f), 0.04f) to
            Color4(0.55f, 0.50f, 0.48f, 1f)
        Prop.KITE -> MeshResource.createBox(Vector3(0.22f, 0.30f, 0.02f), 0.01f) to
            Color4(0.95f, 0.45f, 0.15f, 1f)
        Prop.TRAIN -> MeshResource.createBox(Vector3(0.70f, 0.22f, 0.20f), 0.04f) to
            Color4(0.65f, 0.20f, 0.20f, 1f)
        Prop.COURTYARD -> MeshResource.createBox(Vector3(1.20f, 0.03f, 0.60f), 0.01f) to
            Color4(0.80f, 0.68f, 0.50f, 1f)
    }
    return ModelEntity(
        mesh = mesh,
        material = PhysicallyBasedMaterial.create().apply { setBaseColor(color) },
    ).apply {
        setName("Prop-${prop.name}")
        components[TransformComponent::class.java]?.setPosition(
            SpatialIntegration.propPosition(prop),
        )
    }
}

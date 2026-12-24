package com.mithu

import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.dsl.DefaultWindowContainer
import com.pico.spatial.ui.foundation.dsl.SpatialAppScope
import com.mithu.content.MithuScene

/**
 * Declares Mithu's spatial containers (PICO Spatial SDK DSL).
 * The default window hosts Mithu's perch: the parrot entity, the story
 * props that appear around him (tree, moon, river), and the choice orbs
 * the listener picks to branch the tale — all rendered spatially by
 * SpatialView inside MithuScene.
 */
fun mainApp(scope: SpatialAppScope) = with(scope) {
    DefaultWindowContainer {
        PicoTheme {
            MithuScene()
        }
    }
}

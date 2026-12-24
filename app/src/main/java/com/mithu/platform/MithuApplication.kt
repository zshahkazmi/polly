package com.mithu.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.mithu.mainApp

/**
 * PICO Spatial SDK entry point (SDK 6.2.8, same proven pattern as ProofPipe).
 * Application.onCreate registers the spatial app with launch(::mainApp);
 * MainActivity then mounts the DefaultWindowContainer declared in mainApp.
 */
class MithuApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}

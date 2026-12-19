package com.picovr.cloudtown.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.picovr.cloudtown.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}

package com.tessera.commons.samples

import com.github.ajalt.reprint.core.Reprint
import com.tessera.commons.FossifyApp

class App : FossifyApp() {
    override fun onCreate() {
        super.onCreate()
        Reprint.initialize(this)
    }
}

package com.tessera.commons.samples

import com.github.ajalt.reprint.core.Reprint
import com.tessera.commons.BaseApp

class App : BaseApp() {
    override fun onCreate() {
        super.onCreate()
        Reprint.initialize(this)
    }
}

package com.breno2840.matrix_lab

import android.app.Application

class MatrixLabApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        MatrixSdkRuntime.initialize(this)
    }
}

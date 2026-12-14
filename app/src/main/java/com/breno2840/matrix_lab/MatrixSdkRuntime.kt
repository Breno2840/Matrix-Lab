package com.breno2840.matrix_lab

import android.content.Context
import org.matrix.rustsdk.Android

sealed interface MatrixSdkInitialization {
    data object Ready : MatrixSdkInitialization
    data class Failed(val reason: String) : MatrixSdkInitialization
}

object MatrixSdkRuntime {
    @Volatile
    var state: MatrixSdkInitialization = MatrixSdkInitialization.Failed("Ainda não inicializado")
        private set

    fun initialize(context: Context) {
        state = try {
            Android.init(context.applicationContext)
            MatrixSdkInitialization.Ready
        } catch (error: Exception) {
            MatrixSdkInitialization.Failed(error.javaClass.simpleName)
        } catch (error: LinkageError) {
            MatrixSdkInitialization.Failed(error.javaClass.simpleName)
        }
    }
}

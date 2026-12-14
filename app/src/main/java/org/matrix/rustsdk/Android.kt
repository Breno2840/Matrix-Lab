package org.matrix.rustsdk

import android.content.Context

/**
 * JNI entry point used by the official Matrix Rust SDK Android bindings.
 *
 * The SDK AAR ships the native library; this bridge supplies the Android
 * Context required by its Android-specific TLS integration.
 */
object Android {
    init {
        System.loadLibrary("matrix_sdk_ffi")
    }

    @JvmStatic
    external fun init(context: Context)
}

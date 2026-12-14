package com.breno2840.matrix_lab

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MatrixSdkInitializationTest {
    @Test
    fun nativeMatrixSdkInitializesWhenApplicationStarts() {
        val application = ApplicationProvider.getApplicationContext<MatrixLabApplication>()

        assertNotNull(application)
        assertEquals(MatrixSdkInitialization.Ready, MatrixSdkRuntime.state)
    }
}

package com.breno2840.matrix_lab

import org.junit.Assert.assertEquals
import org.junit.Test

class MatrixLabUnitTest {
    @Test
    fun debugApplicationIdIncludesExpectedSuffix() {
        assertEquals("com.breno2840.matrix_lab.debug", BuildConfig.APPLICATION_ID)
    }

    @Test
    fun versionNameIsStable() {
        assertEquals("0.1.0-debug", BuildConfig.VERSION_NAME)
    }
}

package com.anangkur.wallpaper.utils

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * JVM unit tests for the shared input-validation helpers in `Extension.kt`.
 * These functions touch no Android API, so they run as plain JUnit tests.
 */
class ValidationTest {

    @Test
    fun `validateEmail accepts ordinary addresses`() {
        assertTrue("someone@example.com".validateEmail())
        assertTrue("first.last@sub.example.co.id".validateEmail())
    }

    @Test
    fun `validateEmail rejects malformed addresses`() {
        assertFalse("someone".validateEmail())
        assertFalse("someone@".validateEmail())
        assertFalse("@example.com".validateEmail())
        assertFalse("someone@example".validateEmail())
    }

    @Test
    fun `validatePassword requires at least six characters`() {
        assertFalse("12345".validatePassword())
        assertTrue("123456".validatePassword())
    }

    @Test
    fun `validatePasswordConfirm compares against the original`() {
        assertTrue("secret1".validatePasswordConfirm("secret1"))
        assertFalse("secret1".validatePasswordConfirm("secret2"))
    }

    @Test
    fun `validateName rejects an empty value`() {
        assertFalse("".validateName())
        assertTrue("Walla".validateName())
    }
}

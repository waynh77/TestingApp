package com.example.testingapp

import junit.framework.TestCase.assertEquals
import org.junit.Before
import org.junit.Test

class MathUtilsTest {
    private lateinit var mathUtils: MathUtils
    @Before
    fun setUp() {
// Dieksekusi otomatis sebelum SETIAP metode @Test berjalan
        mathUtils = MathUtils()
    }
    @Test
    fun testAdd_positiveNumbers_returnsCorrectSum() {
        val result = mathUtils.add(2, 3)
        assertEquals(5, result)
    }
    @Test
    fun testAdd_negativeAndPositive_returnsCorrectSum() {
        val result = mathUtils.add(-2, 3)
        assertEquals(1, result)
    }
    @Test
    fun testDivide_validNumbers_returnsQuotient() {
        val result = mathUtils.divide(10, 4)
        assertEquals(2.5, result, 0.0001)
    }
    @Test(expected = IllegalArgumentException::class)
    fun testDivide_byZero_throwsException() {
        mathUtils.divide(10, 0)
    }
    @Test
    fun testParseAndAdd_validStrings_returnsSum() {
        assertEquals(15, mathUtils.parseAndAdd(" 7 ", "8"))
    }
}
package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import java.io.File
import kotlin.test.Test

class Dec04TestStep1 {
    val dec = Dec04()

    @Test
    fun step1_example1() {
        val input = "rgbrgbrgbr"
        val result = dec.step1(listOf(input))
        assertEquals(3, result)
    }

    @Test
    fun step1_example2() {
        val input = "?rv"
        val result = dec.step1(listOf(input))
        assertEquals(2, result)
    }

    @Test
    fun step1_example3() {
        val input = "o??v???y"
        val result = dec.step1(listOf(input))
        assertEquals(5, result)
    }

    @Test
    fun step1_example4() {
        val input = "??b?????"
        val result = dec.step1(listOf(input))
        assertEquals(1, result)
    }

    @Test
    fun step1_example5() {
        val input = "???"
        val result = dec.step1(listOf(input))
        assertEquals(1, result)
    }

    @Test
    fun step1_fullExample() {
        val input = """
rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???
        """.trimIndent()
        val result = dec.step1(input.lines())
        assertEquals(16, result)
    }

    @Test
    fun step1() {
        val file = File(ClassLoader.getSystemResource("2026/dec04.txt").file)
        assertTrue(file.exists())
        val lines = file.readLines()
        val result = dec.step1(lines)
        assertEquals(7862, result)
    }
}
package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Dec05TestStep1 {
    val dec = Dec05()


    @Test
    fun step1_example() {
        val input = "[9] [*9] [/2] [1->9] [oct] [bksp]"
        val buttons = input.split(Regex("\\s+"))
        val result = dec.step1(buttons)
        assertEquals(4268, result)
    }

    @Test
    fun step1_real() {
        val file = File(ClassLoader.getSystemResource("2026/dec05.txt").file)
        assertTrue(file.exists())
        val input = file.readText()
        val buttons = input.split(Regex("\\s+"))
        val result = dec.step1(buttons)
        assertEquals(25445, result)
    }
}

package de.tanschmi.kotlin.aoc2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Dec08Test {
    val dec = Dec08()

    @Test
    fun step1_exampleInput() {
        val seed = "abcde"
        val result = dec.step1(seed, 60, 8)
        assertEquals("dceacbed", result)
    }

    @Test
    fun step1_realInput() {
        val file = File(ClassLoader.getSystemResource("2026/dec08.txt").file)
        val input = file.readLines()

        val seed = input.first { it.startsWith("Seed:") }
            .substringAfter("Seed:")
            .trim()
        val start = input.first { it.startsWith("Password start:") }
            .substringAfter("Password start:")
            .trim()
            .toInt()
        val length = input.first { it.startsWith("Password length:") }
            .substringAfter("Password length:")
            .trim()
            .toInt()

        val result = dec.step1(seed, start, length)
        assertEquals("ktwbdknvwtcdktwb", result)
    }

    @Test
    fun step2_example() {
        val seed = "abcde"
        val result = dec.step2(seed, 60, 8)
        assertEquals("edebcaac", result)
    }

    @Test
    fun step2_real() {
        val file = File(ClassLoader.getSystemResource("2026/dec08.txt").file)
        val input = file.readLines()

        val seed = input.first { it.startsWith("Seed:") }
            .substringAfter("Seed:")
            .trim()
        val start = input.first { it.startsWith("Password start:") }
            .substringAfter("Password start:")
            .trim()
            .toInt()
        val length = input.first { it.startsWith("Password length:") }
            .substringAfter("Password length:")
            .trim()
            .toInt()

        val result = dec.step2(seed, start, length)
        assertEquals(0, result)
    }
}
package de.tanschmi.kotlin.aoc2025

import de.tanschmi.kotlin.FileReader
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.File

class Dec11Test {

    val dec11 = Dec11()

    @Test
    fun step1() {
        val file = File(ClassLoader.getSystemResource("2025inputs/dec11.txt").file)
        assertTrue(file.exists())
        val lines = FileReader().readLines(file)
        assertNotNull(lines)
        val sum: Int = dec11.step1(lines)
        assertEquals(786, sum)
    }

    @Test
    fun step1_exampleInput() {
        val exampleInput = """
        aaa: you hhh
        you: bbb ccc
        bbb: ddd eee
        ccc: ddd eee fff
        ddd: ggg
        eee: out
        fff: out
        ggg: out
        hhh: ccc fff iii
        iii: out""".trimIndent()

        val dec11 = Dec11()
        val lines = exampleInput.lines()
        val pathCount = dec11.step1(lines)
        assertEquals(5, pathCount)
    }

    @Test
    fun step2_exampleInput() {
        val exampleInput = """
        svr: aaa bbb
aaa: fft
fft: ccc
bbb: tty
tty: ccc
ccc: ddd eee
ddd: hub
hub: fff
eee: dac
dac: fff
fff: ggg hhh
ggg: out
hhh: out""".trimIndent()
        val nodes = listOf("dac", "fft")

        val paths = dec11.step2(exampleInput.lines(), nodes)
        assertEquals(2L, paths)
    }

    @Test
    fun step2() {
        val file = File(ClassLoader.getSystemResource("2025inputs/dec11.txt").file)
        assertTrue(file.exists())
        val lines = FileReader().readLines(file)
        assertNotNull(lines)
        val nodes = listOf("dac", "fft")
        val sum: Long = dec11.step2(lines, nodes)
        assertEquals(495845045016588L, sum)
    }
}
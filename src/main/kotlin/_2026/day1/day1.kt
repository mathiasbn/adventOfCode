package _2026.day1

import util.readInputLines
import kotlin.collections.last
import kotlin.collections.plus
import kotlin.math.absoluteValue

fun solvePart1(input: List<String>): Long =
    input.map { it.trim().toLong() }
        .groupBy{it}.values.sortedByDescending { it.size }
        .take(3).map { it.first() }.reduce(Long::times)

fun solvePart2(input: List<String>): Long =
    input.map { it.trim().toLong() }
    .groupBy{it}.values.sortedBy { it.size }
    .take(3).map { it.first() }.reduce(Long::times)


fun main() {
    solvePart1(
        readInputLines("_2026/day1_part1")
    )
        .also { println("Part one result: $it") }

    solvePart2(
        readInputLines("_2026/day1_part1")
    )
        .also { println("Part two result: $it") }
}
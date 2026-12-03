package _2026.day2

import util.readInputLines

fun waypointSeq() = sequence {
    while (true) {
        "roygbv".forEach { yield(it.toString()) }
    }
}

class Waypoints(val waypoints: Iterator<String> = waypointSeq().iterator().also { it.next() }) :
    Sequence<String> by waypoints.asSequence() {
    fun jumpToNextWaypointOf(waypointColor: String) =
        waypoints.asSequence().takeWhile { it != waypointColor }.toList().size + 1
}

fun rearrangeProgram(program: String): String {
    return program.filter { it == 'r' } +
            program.filter { it == 'v' }+
            program.filter { it == 'b' } +
            program.filter { it == 'g' } +
            program.filter { it == 'y' } +
            program.filter { it == 'o' }
}

fun solvePart1(input: List<String>): Int {
    val waypoints = Waypoints()
    return input.first().map { code -> waypoints.jumpToNextWaypointOf(code.toString()) }
        .sum()
}

fun solvePart2(input: List<String>): Int = solvePart1(listOf(rearrangeProgram(input.first())))


fun main() {
    solvePart1(
        readInputLines("_2026/day2_part1")
    )
        .also { println("Part one result: $it") }

    solvePart2(
        readInputLines("_2026/day2_part1")
    )
        .also { println("Part two result: $it") }
}
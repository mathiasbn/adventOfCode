package _2025.day7

import util.Direction
import util.Grid
import util.Point
import util.readInputLines

fun solvePart1(input: List<String>): Int {
    val grid = Grid(input)
    return (1..<input.size).sumOf {
        countSplitters(it, grid).also {
            grid.print()
            println()
        }
    }
}

fun countSplitters(
    row: Int,
    grid: Grid,
): Int {
    return grid.row(row - 1)
        .filter { it.value in listOf("|", "S") }
        .sumOf { prevRowBeam ->
            val potentialBeam = grid.get(prevRowBeam.point.step(Direction.D))!!
            when (potentialBeam.value) {
                "." -> {
                    grid[potentialBeam.point] = "|"
                    0
                }

                "^" -> {
                    listOf(
                        potentialBeam.point.step(Direction.L),
                        potentialBeam.point.step(Direction.R)
                    )
                        .forEach {
                            if (grid.contains(it) && grid.valueOf(it) == ".")
                                grid[it] = "|"
                        }
                    1
                }

                else -> 0 //Already updated by splitter to the left
            } as Int
        }
}

fun solvePart2(input: List<String>): Long =
    produceTimelines(Grid(input))
        .sumOf { it.timelinesToHere }

fun List<TimelineContainer>.merge() =
    groupBy { it.last }
        .map { TimelineContainer(it.key, it.value.sumOf { it.timelinesToHere }) }

data class TimelineContainer(val last: Point, val timelinesToHere: Long)

fun produceTimelines(grid: Grid): List<TimelineContainer> {
    val initial = listOf(TimelineContainer(Point(grid.rows[0].indexOf("S"), 0), 1))
    val what = (1..<grid.rows.size)
        .fold(initial) { timelines, _ ->
            timelines.flatMap { timeline ->
                val next = grid[timeline.last.step(Direction.D)]!!
                when (next.value) {
                    "." -> listOf(timeline.copy(last = next.point))
                    "^" ->
                        listOf(next.point.step(Direction.L), next.point.step(Direction.R))
                            .filter { grid.contains(it) }
                            .map { TimelineContainer(it, timeline.timelinesToHere) }

                    else -> throw Exception()
                }
            }.merge()
        }
    return what
}


fun main() {
    solvePart1(
        readInputLines("_2025/day7_part1")
    )
        .also { println("Part one result: $it") }

    solvePart2(
        readInputLines("_2025/day7_part1")
    )
        .also { println("Part two result: $it") }
}
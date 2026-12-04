package _2026.day3

import util.Grid
import util.GridPoint
import util.Point
import util.readInputLines

fun Sequence<GridPoint>.filterIsTree() = this.filter { it.value.isTree() }
fun List<GridPoint>.filterIsTree() = this.filter { it.value.isTree() }
fun String.isTree(): Boolean = this == "#"


fun solvePart1(input: List<String>): Int {
    val grid = Grid(input)
    return grid.rowIterator().filterIsTree().map { topLeft ->
        grid.row(topLeft.point.y).filterIsTree().filter { topRight ->
            val squareLength = (topLeft.point.x..topRight.point.x).count() - 1
            topLeft.point.x < topRight.point.x &&
                    grid[topLeft.point.copy(y = topLeft.point.y + squareLength)]?.value?.isTree() ?: false &&
                    grid[topRight.point.copy(y = topRight.point.y + squareLength)]?.value?.isTree() ?: false
        }
    }.sumOf { it.count() }
}

fun solvePart2(input: List<String>): Int {
    val grid = Grid(input)
    return grid.rowIterator().filterIsTree().flatMap { topLeft ->
        grid.rowIterator().filterIsTree().mapNotNull { topRight ->
            val xLength = (topLeft.point.x..topRight.point.x).count() - 1
            val yLength = topRight.point.y - topLeft.point.y
            val bottomLeft = grid[Point(topLeft.point.x - yLength, topLeft.point.y + xLength)]
            val bottomRight = grid[Point(topRight.point.x - yLength, topRight.point.y + xLength)]
            if (topLeft.point.x < topRight.point.x &&
                bottomLeft?.value?.isTree() ?: false &&
                bottomRight?.value?.isTree() ?: false
            )
                setOf(topRight, topLeft, bottomRight, bottomLeft)
            else
                null
        }.toSet()
    }.toSet().count()
}


fun main() {
    solvePart1(
        readInputLines("_2026/day3_part1")
    )
        .also { println("Part one result: $it") }

    solvePart2(
        readInputLines("_2026/day3_part1")
    )
        .also { println("Part two result: $it") }
}
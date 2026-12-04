package _2026.day3

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import util.trimSplitRemoveEmptyLines

class Day3 : FunSpec({
    test("partOneExample1") {
        solvePart1(
            """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 1
        solvePart1(
            """
                .#..#
                .....
                .....
                .#..#
                .....
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 1
        solvePart1(
            """
                .....
                .....
                .##..
                .##..
                .....
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 1
        solvePart1(
            """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 1
    }

    test("partOneExample2") {
        solvePart1(
            """
                #..#
                .##.
                .##.
                #..#
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 2
         solvePart1(
            """
                #...#
                .....
                ..#.#
                .....
                #.#.#
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 2
         solvePart1(
            """
                #...#..
                .......
                ..#...#
                .......
                #...#..
                .......
                ..#...#
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 2
         solvePart1(
            """
                .##..
                .##.#
                .....
                #.##.
                ..##.
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 2
    }

    test("PartTwoExample") {
        solvePart2(
            """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 1
        solvePart2(
            """
                .#...
                ....#
                .....
                #....
                ...#.
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 1
        solvePart2(
            """
                ..#..
                .....
                #...#
                .....
                ..#..
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 1
        solvePart2(
            """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 1
        solvePart2(
            """
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 6
        solvePart2(
            """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 6
        solvePart2(
            """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 5
        solvePart2(
            """
                #######
                #######
                #######
                #######
                #######
                #######
                #######
            """.trimIndent().trimSplitRemoveEmptyLines()
        ) shouldBe 196
    }

})


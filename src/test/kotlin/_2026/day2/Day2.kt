package _2026.day2

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import util.trimSplitRemoveEmptyLines

class Day2 : FunSpec({

    test("Infinite sequence") {
        Waypoints().take(12).joinToString("") shouldBe "oygbvroygbvr"
    }

    test("Measure distance") {
        Waypoints().also{it.jumpToNextWaypointOf("r")}.take(1).joinToString() shouldBe "o"
        Waypoints().also{it.jumpToNextWaypointOf("r")}.jumpToNextWaypointOf("o") shouldBe 1
        Waypoints().also{it.jumpToNextWaypointOf("r")}.jumpToNextWaypointOf("v") shouldBe 5
        Waypoints().also{it.jumpToNextWaypointOf("r")}.jumpToNextWaypointOf("r") shouldBe 6
    }

    test("rearrange code"){
        rearrangeProgram("orr") shouldBe "rro"
        rearrangeProgram("vrvbvg") shouldBe "rvvvbg"
    }

    test("partOneExample1") {
        solvePart1(
            """roygbv""".trimSplitRemoveEmptyLines()
        ) shouldBe 11
    }
    test("partOneExample2") {
        solvePart1(
            """vbgyor""".trimSplitRemoveEmptyLines()
        ) shouldBe 30
    }
    test("partOneExample3") {
        solvePart1(
            """vvvvvv""".trimSplitRemoveEmptyLines()
        ) shouldBe 35
    }

    test("PartTwoExample1") {
        solvePart2(
            """vrvbvg""".trimSplitRemoveEmptyLines()
        ) shouldBe 33
    }
    test("PartTwoExample2") {
        solvePart2(
            """groovyyoyo""".trimSplitRemoveEmptyLines()
        ) shouldBe 55
    }
    test("PartTwoExample3") {
        solvePart2(
            """roygbvroygbvroygbv""".trimSplitRemoveEmptyLines()
        ) shouldBe 103
    }

})


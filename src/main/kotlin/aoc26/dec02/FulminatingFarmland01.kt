package aoc26.dec02

import helper.Parser


fun main() {
    val program = Parser().readToCharList("/aoc26/dec02/fulminating-farmland.txt")
        .toMutableList()

    val colorSequence = ColorSequence("roygbv")

    var lastPosition = 'r'
    var overallSteps = 0
    program.forEach { i ->
        overallSteps += colorSequence.calculateDistance(lastPosition, i)
        lastPosition = i
    }

    println(overallSteps)

}
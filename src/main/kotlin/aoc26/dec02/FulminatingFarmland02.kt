package aoc26.dec02

import helper.Parser


fun main() {
    val program = Parser().readToCharList("/aoc26/dec02/fulminating-farmland.txt")
        .toMutableList()

    val colorSequence = ColorSequence("roygbv")

    var lastPosition = 'r'
    var overallSteps = 0
    while (program.isNotEmpty()){
        val targetChar = colorSequence.getMaximumDistance(lastPosition, program)
        overallSteps += colorSequence.calculateDistance(lastPosition, targetChar)
        lastPosition = targetChar
        program.remove(targetChar)
    }

    println(overallSteps)
}
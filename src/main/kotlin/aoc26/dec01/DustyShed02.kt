package aoc26.dec01

import helper.Parser


fun main() {
    val input = Parser().readFile("/aoc26/dec01/dusty-shed.txt")

    val relevantItems = input.collectRelevantItems { it }

    val result = relevantItems.fold(1) { acc, item -> acc * item.first.toInt() }

    println(result)
}

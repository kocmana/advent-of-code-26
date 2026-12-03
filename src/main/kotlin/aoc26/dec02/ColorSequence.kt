package aoc26.dec02

class ColorSequence(input: String) {

    val colorSequence: Map<Char, Int> = input.withIndex()
        .associateBy({ it.value }, { it.index })

    fun getMaximumDistance(start: Char, options: List<Char>) =
        options.asSequence()
            .distinct()
            .maxBy { calculateDistance(start, it) }


    fun calculateDistance(startChar: Char, targetChar: Char): Int {
        var distance = colorSequence[targetChar]!! - colorSequence[startChar]!!
        if (distance <= 0) {
            distance += colorSequence.size;
        }
        return distance
    }
}
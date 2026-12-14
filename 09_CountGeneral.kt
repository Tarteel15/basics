fun countGeneral(numbers: IntArray) {
    val counts = mutableMapOf<Int, Int>()
    for (n in numbers) counts[n] = (counts[n] ?: 0) + 1
    for ((number, count) in counts) println("$number->$count")
}

fun main() {
    countGeneral(intArrayOf(1, 2, 3, 1, 3, 6))
}

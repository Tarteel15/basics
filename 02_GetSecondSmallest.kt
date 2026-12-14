fun getSecondSmallest(numbers: IntArray): Int {
    var smallest = numbers[0]
    for (n in numbers) if (n < smallest) smallest = n
    var second = Int.MAX_VALUE
    for (n in numbers) if (n > smallest && n < second) second = n
    return second
}

fun main() {
    println(getSecondSmallest(intArrayOf(1, 9, 0, 5, 4, 2)))
}

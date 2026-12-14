fun getMin(numbers: IntArray): Int {
    var min = numbers[0]
    for (n in numbers) if (n < min) min = n
    return min
}

fun main() {
    println(getMin(intArrayOf(8, 0, 1, 5)))
}

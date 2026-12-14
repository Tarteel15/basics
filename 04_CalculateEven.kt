fun calculateEven(numbers: IntArray): Int {
    var sum = 0
    for (n in numbers) if (n % 2 == 0) sum += n
    return sum
}

fun main() {
    println(calculateEven(intArrayOf(1, 4, 2, 5, -1, 8)))
}

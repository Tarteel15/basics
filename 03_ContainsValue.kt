fun containsValue(numbers: IntArray, target: Int) {
    for (n in numbers) {
        if (n == target) {
            println("Yes")
            return
        }
    }
    println("No")
}

fun main() {
    containsValue(intArrayOf(8, 0, 1, 5), 1)
}


fun main() {
    println("Задача 1")
    val num = (1..10).toList().toIntArray()
    for (i in 1..num.size step 2) {
        println(num[i])
    }
    println("Задача 2")
    val array = (1..15).toList().toIntArray()
    for (num in array) {
        val result = when {
            num < 0 -> "negative"
            num == 0 -> "zero"
            num in 1..9 -> "small"
            else -> "big"
        }
        println("$num: $result")
    }
    println("Задача 3")
    val n=5
    val  numbers= (-n..n-1).toList().toIntArray()
    for (i in numbers.indices step 2) {
        val num = numbers[i]

        val result = when {
            num < 0 -> "minus"
            num == 0 -> "zero"
            num % 2 == 0 -> "even"
            else -> "odd" // Положительное нечетное
        }

        println("Индекс $i, число $num: $result")
    }

}
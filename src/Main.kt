import kotlin.random.Random
fun main() {
    val stores = 10
    val months = 12

    val income = Array(stores) { Array(months) { Random.nextInt(50_000, 500_000) } }

    println("Доходы магазинов по месяцам (в руб.):")
    print("Магазин\\Мес")
    for (m in 1..months) print("\t$m")
    println()
    for (i in 0 until stores) {
        print("Магазин ${i + 1}")
        for (j in 0 until months) print("\t${income[i][j]}")
        println()
    }

    print("\nВведите номер магазина (1..$stores): ")
    val num = readLine()?.toIntOrNull()
    if (num == null || num !in 1..stores) {
        println("Некорректный номер магазина.")
        return
    }

    val row = num - 1
    var sum = 0
    for (j in 0 until months) {
        sum += income[row][j]
    }
    val average = sum.toDouble() / months

    println("Среднемесячный доход магазина №$num: ${"%.2f".format(average)} руб.")

    //Одномерный массив

    val size = 10

    val array = IntArray(size) { Random.nextInt(1, 100) }

    println("Массив: ${array.joinToString(", ")}")

    var sum1 = 0
    for (i in 1 until size step 2) {
        sum1 += array[i]
    }

    println("Сумма 2-го, 4-го, 6-го и т. д. элементов: $sum1")
}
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
    var sum = 0L
    for (j in 0 until months) {
        sum += income[row][j]
    }
    val average = sum.toDouble() / months

    println("Среднемесячный доход магазина №$num: ${"%.2f".format(average)} руб.")
}
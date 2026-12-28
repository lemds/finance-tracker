import java.io.File
import java.time.LocalDate

// Personal finance tracker CLI. Data is stored in a plain CSV: date,type,category,amount,description
val dataFile = File("transactions.csv")

data class Tx(val date: String, val type: String, val category: String, val amount: Double, val description: String)

fun load(): List<Tx> =
    if (!dataFile.exists()) emptyList()
    else dataFile.readLines().filter { it.isNotBlank() }.map {
        val p = it.split(",", limit = 5)
        Tx(p[0], p[1], p[2], p[3].toDouble(), p.getOrElse(4) { "" })
    }

fun save(tx: Tx) = dataFile.appendText("${tx.date},${tx.type},${tx.category},${tx.amount},${tx.description.replace(",", " ")}\n")

fun bar(value: Double, max: Double): String = "#".repeat(if (max == 0.0) 0 else ((value / max) * 30).toInt())

fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "income", "expense" -> {
            if (args.size < 4) { println("Usage: income|expense <category> <amount> <description>"); return }
            val amount = args[2].toDoubleOrNull()
            if (amount == null || amount <= 0) { println("Amount must be a positive number"); return }
            save(Tx(LocalDate.now().toString(), args[0], args[1], amount, args.drop(3).joinToString(" ")))
            println("Saved ${args[0]}: ${args[1]} %.2f".format(amount))
        }
        "report" -> {
            val txs = load()
            val income = txs.filter { it.type == "income" }.sumOf { it.amount }
            val expense = txs.filter { it.type == "expense" }.sumOf { it.amount }
            println("Income : %10.2f".format(income))
            println("Expense: %10.2f".format(expense))
            println("Balance: %10.2f".format(income - expense))
            val byCat = txs.filter { it.type == "expense" }.groupBy { it.category }.mapValues { e -> e.value.sumOf { it.amount } }
            val max = byCat.values.maxOrNull() ?: 0.0
            println("\nExpenses by category:")
            byCat.entries.sortedByDescending { it.value }.forEach { (c, v) -> println("%-12s %9.2f %s".format(c, v, bar(v, max))) }
        }
        else -> println("Usage:\n  income <category> <amount> <description>\n  expense <category> <amount> <description>\n  report")
    }
}

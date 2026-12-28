# Finance Tracker (Kotlin)

A command-line personal finance tracker. Record income and expenses, then see your
balance and a text chart of spending by category. Data lives in `transactions.csv`.

## Requirements
- Kotlin compiler (`kotlinc`) and a JDK 11+

## Build and run
```bash
kotlinc Finance.kt -include-runtime -d finance.jar
java -jar finance.jar income salary 3000 "Monthly salary"
java -jar finance.jar expense food 45.90 "Groceries"
java -jar finance.jar expense transport 12 "Bus card"
java -jar finance.jar report
```

## Sample report
```
Income :    3000.00
Expense:      57.90
Balance:    2942.10
```

## Ideas to extend
- Monthly filters, budgets per category, export to a chart image
- Move storage to SQLite

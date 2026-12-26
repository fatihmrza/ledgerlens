P.S: I built LedgerLens to practice Java and SQL without help of any LLMs. It imports transactions from CSV files into PostgreSQL and lets me see how much I spent by category.

# LedgerLens
LedgerLens is a personal finance backend that imports accounts, categories, and transactions from CSV files into PostgreSQL. Its REST API lets you browse transactions and see how much you spent in each category and account over a selected period.

## Features

- Import accounts, categories, and transactions from CSV. Transaction imports use JDBC batches and skip existing transaction IDs.
- List accounts and categories, look up individual records by ID, and find a category's direct children.
- Filter transactions by account, category, and date range.
- Report total spending, expense count, and average expense per category and account. Each row has its account's currency; the API does not convert or combine currencies.

**Stack:** Java 21, Maven, Javalin, PostgreSQL, JDBC, Flyway, Apache Commons CSV, and org.json.

## Run locally

1. Install JDK 21, Maven, and PostgreSQL. You can also run PostgreSQL in Docker.
2. Clone the project and open it as a Maven project in IntelliJ IDEA:

   ```bash
   git clone https://github.com/fatihmrza/ledgerlens.git
   cd ledgerlens
   ```

3. Create a PostgreSQL database named `ledgerlens` and use a database role with permission to create tables in it. Configure these environment variables in the IntelliJ run configuration for `ledger.lens.Main`:

   | Variable | Example |
   | --- | --- |
   | `DB_URL` | `jdbc:postgresql://localhost:5433/ledgerlens` |
   | `DB_USER` | `ledgerlens` |
   | `DB_PASSWORD` | Your local database password |

   The current JDBC connection expects PostgreSQL at `localhost:5433/ledgerlens`. If you run PostgreSQL in Docker, map host port `5433` to container port `5432`. If you change the host port or database name, update both `DB_URL` (used by Flyway) and the JDBC URL in `DatabaseConnection.getConnection()`.

4. Run `ledger.lens.Main`. Flyway applies the database migrations at startup. The API listens at `http://localhost:8080`.

### Import demo data

Save these three files in a local `demo-data/` folder under the project root. Import accounts and categories before transactions so their IDs are available for lookups and reports.

**`accounts.csv`**

```csv
id,name,currency
2,Debit Card,EUR
```

**`categories.csv`**

```csv
id,name,parentCategoryId
3,Food,0
20,Groceries,3
```

The example uses `0` for the top-level category so the CSV parent ID can be read as an integer.

**`transactions.csv`**

```csv
id,categoryId,accountId,date,amount,description
101,20,2,2026-03-12T18:30:00,-24.50,Weekly groceries
102,20,2,2026-03-19T17:15:00,-10.50,Market
103,20,2,2026-04-01T00:00:00,-9.00,Groceries in April
```

CSV import is available through Java methods, separate from the read API. For a local demo, call these methods on the existing `management` instance in `Main`, after it is created and before the server starts. For this temporary demo, declare `throws SQLException, IOException` on `main` and import `java.sql.SQLException` and `java.io.IOException` if needed.

```java
management.insertAccountDatabase("demo-data/accounts.csv");
management.insertCategoryDatabase("demo-data/categories.csv");
management.insertTransactionDatabase("demo-data/transactions.csv");
```

Use a fresh demo database for the example and remove the temporary import calls after seeding. Real CSVs and database credentials should stay local.

## API

| Method and path | Description | Query parameters |
| --- | --- | --- |
| `GET /accounts` | List accounts | — |
| `GET /accounts/{id}` | Look up an account | — |
| `GET /categories` | List categories or direct children of a parent | `parentId` |
| `GET /categories/{id}` | Look up a category | — |
| `GET /transactions` | List matching transactions | `accountId`, `categoryId`, `start`, `end` |
| `GET /transactions/{id}` | Look up a transaction | — |
| `GET /categories/summaries` | Summarize expenses by category and account | `accountId`, `categoryId`, `start`, `end` |

Filters are optional and can be combined. If you provide a date range, `start` is inclusive and `end` is exclusive. Use `YYYY-MM-DDTHH:mm:ss` for transaction filters and `YYYY-MM-DD` for summary filters.

```bash
# Direct children of Food
curl 'http://localhost:8080/categories?parentId=3'

# Groceries transactions during March
curl 'http://localhost:8080/transactions?accountId=2&categoryId=20&start=2026-03-01T00:00:00&end=2026-04-01T00:00:00'

# Spending summary for the same account, category, and month
curl 'http://localhost:8080/categories/summaries?accountId=2&categoryId=20&start=2026-03-01&end=2026-04-01'
```

Expected summary with the demo files:

```json
[
  {
    "category_name": "Groceries",
    "account_name": "Debit Card",
    "currency": "EUR",
    "total_expense": 35.00,
    "number_of_transactions": 2,
    "average_transaction_cost": 17.50
  }
]
```

Summaries count only negative transactions and display spending as positive amounts. A category filter matches that category directly, so choosing `Food` does not include spending in `Groceries`.

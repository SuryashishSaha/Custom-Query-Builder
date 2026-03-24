# 🧩 Fluent SQL Query Builder (Java)

A lightweight and type-safe **SQL Query Builder** implemented using the **Builder Design Pattern** in Java.
It allows you to construct SQL queries using a clean, fluent API instead of writing raw SQL strings.

---

## 🚀 Features

* Fluent API (method chaining)
* Supports:

  * `SELECT`
  * `FROM`
  * `WHERE`
  * `JOIN` (INNER, LEFT)
  * `GROUP BY`
  * `ORDER BY`
* Built-in validation for required clauses
* Readable and maintainable query construction

---

## 📦 Example Usage

```java
Query q4 = new QueryBuilder()
    .select("u.name", "SUM(o.amount)")
    .from("users u")
    .leftJoin("orders o", "u.id = o.user_id")
    .groupBy("u.name")
    .orderBy("u.name")
    .build();
```

---

## 🧾 Generated SQL

```sql
SELECT u.name, SUM(o.amount)
FROM users u
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.name
ORDER BY u.name;
```

---

## 🏗️ Design Pattern Used

### Builder Design Pattern

This project follows the **Builder Pattern**, which helps in:

* Constructing complex objects step-by-step
* Improving readability with method chaining
* Avoiding large constructors with multiple parameters

---

## 📁 Project Structure

```text
src/
 ├── QueryBuilder.java
 ├── Query.java
 └── Main.java
```

---

## ⚙️ How It Works

1. **QueryBuilder**

   * Collects different parts of the SQL query
   * Provides chainable methods

2. **Query**

   * Final immutable object containing the SQL string

3. **build()**

   * Validates required fields (`SELECT`, `FROM`)
   * Returns the final query

---

## ✅ Validation Rules

* `SELECT` clause is mandatory
* `FROM` clause is mandatory
* Optional clauses:

  * JOIN
  * WHERE
  * GROUP BY
  * ORDER BY

---

## 📌 Sample Extension Ideas

* Add `HAVING` clause support
* Add `LIMIT / OFFSET`
* Support parameterized queries (PreparedStatement)
* Add support for `RIGHT JOIN`, `FULL JOIN`
* SQL dialect customization (MySQL, PostgreSQL, etc.)

---

## 🧪 Sample Output

```text
SELECT u.name, SUM(o.amount)
FROM users u
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.name
ORDER BY u.name
```

---

## 🛠️ Requirements

* Java 8 or above

---

## 👤 Author

**Nasir Hossain**

---

## 📜 License

This project is for educational purposes.

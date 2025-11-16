# Report - Oracle-Backed ATM Mini Project

## Objective
Build a small demonstration that integrates Java applications with an Oracle-compatible relational database using JDBC. The project simulates simple ATM operations (authentication, deposit, withdrawal, and transaction history) while persisting data in relational tables.

## Schema
Two primary tables:
- ACCOUNTS (id, username, pin, balance)
- TRANSACTIONS (id, account_id, type, amount, created_at)

## Implementation
- SQL scripts create schema and provide sample data.
- DBManager.java handles JDBC connection, CRUD operations, and transaction recording using prepared statements.
- Main.java offers a simple console UI for login, operations, and admin tasks.

## Limitations & Notes
- PINs are stored in plaintext for simplicity; use hashing for production.
- No connection pooling in this demo; consider HikariCP for production.
- Oracle JDBC driver must be provided by the user due to licensing.

## Future Work
- Use connection pooling, password hashing, and a web UI.
- Add audit logging and better error handling.

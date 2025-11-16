# Oracle-Backed ATM Mini Project

This mini-project demonstrates integrating Java (JDBC) with an Oracle-compatible database.
It includes SQL scripts to create the schema, sample data, and Java code to connect and perform basic operations.

**Note:** Oracle JDBC driver (ojdbc) is NOT included due to licensing. See instructions below.

## Contents
- sql/create_tables.sql  -> create schema and tables
- sql/sample_data.sql    -> insert sample accounts and transactions
- src/com/oracleatm/Account.java
- src/com/oracleatm/DBManager.java
- src/com/oracleatm/Main.java
- pom.xml                -> build (exec plugin included)
- README.md
- report.md
- demo_instructions.txt

## Requirements
- JDK 11+ (JDK 20 recommended)
- Oracle Database or Oracle XE (or an Oracle-compatible DB)
- Oracle JDBC driver (ojdbc8/ojdbc11) - download from Oracle and place in project's lib/ or install to your local Maven repo.

## How to add Oracle JDBC driver (quick)
Option A - Put jar into lib/ and add to classpath when running.
Option B - Install to local Maven repo:
  mvn install:install-file -Dfile=/path/to/ojdbc11.jar -DgroupId=com.oracle -DartifactId=ojdbc -Dversion=11.2.0 -Dpackaging=jar
Then add dependency in pom.xml (see comments in pom.xml).

## Run (using javac/java)
1. Create DB and run SQL scripts (see demo_instructions.txt)
2. Compile:
   javac --release 20 -d out src/com/oracleatm/*.java
3. Run with JDBC driver on classpath:
   java -cp "out;lib/ojdbc11.jar" com.oracleatm.Main

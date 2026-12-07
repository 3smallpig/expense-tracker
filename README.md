# Expense Tracker

## Purpose

Expense Tracker is a Kotlin command-line application for recording, viewing, deleting
and summarising personal expenses.

## Commands

```text
add <amount> <category> <yyyy-MM-dd> <description>
list
delete <id>
summary <yyyy-MM>
help
exit
```

## Example

```text
add 25.50 food 2026-11-30 lunch
list
summary 2026-11
delete 1
```

## Build

Windows:

```text
.\gradlew.bat build
```

## Run

Use IntelliJ IDEA to run `Main.kt`.

## Data storage

Expenses are stored in `data/expenses.db`.

## Data structures

The application uses `LinkedHashMap<Long, Expense>` to store expenses by ID
while preserving insertion order.

It uses `TreeMap<String, BigDecimal>` to produce sorted category totals
for monthly summaries.

## Architecture

- `Main.kt`: command-line interaction
- `CommandParser.kt`: command parsing and validation
- `ExpenseService.kt`: business rules
- `ExpenseRepository.kt`: persistence
- `Expense.kt`: domain model

## Testing

Tests cover command parsing, listing expenses, deleting expenses,
monthly summaries and invalid input.

Run the tests with:

```text
.\gradlew.bat test
```

## Static analysis

Static analysis is configured in the Gradle build and is run before submission.

## Reflection

Using Git branches, pull requests, automated tests and static analysis made
the development process easier to review and helped identify errors earlier.

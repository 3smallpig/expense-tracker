# Expense Tracker

## Purpose

Expense Tracker is a Kotlin command-line application for recording, viewing, deleting
and summarising personal expenses. Each expense stores an amount, a category, a date
and a description, and the data is persisted to a local file.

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

The Gradle wrapper is committed and all dependency versions are pinned in
`gradle/libs.versions.toml`. A clean clone should build on a laboratory machine.

## Run

Use IntelliJ IDEA to run `Main.kt`, or from the command line:

```text
.\gradlew.bat run
```

## Data storage

Expenses are stored in `data/expenses.db` (plain text, one record per line, fields
separated by `|`). This file is runtime data and is ignored by Git.

## Data structures

- `LinkedHashMap<Long, Expense>` stores expenses by ID while preserving insertion order.
- `TreeMap<String, BigDecimal>` produces category totals in sorted order for monthly
  summaries.

## Architecture

- `Main.kt`: command-line interaction loop
- `CommandParser.kt`: command parsing and argument validation
- `ExpenseService.kt`: business rules and input validation
- `ExpenseRepository.kt`: file persistence and data access
- `Expense.kt`: domain model

## Branching model

- `main` — the default and protected integration branch; every feature is merged back
  into it through a pull request.
- `feature/add-expense`, `feature/list-expenses`, `feature/delete-expense`,
  `feature/monthly-summary` — one short-lived branch per feature, cut from `main`,
  implemented and pushed, then merged via PR.
- `master` — an early legacy branch kept from the initial scaffold; it is no longer
  the integration branch.

## Testing

The test suite covers command parsing, listing, deleting, monthly summaries and
invalid input. There are 11 unit tests, all passing.

Run the tests with:

```text
.\gradlew.bat test
```

### Coverage

Coverage is produced as a build task (JaCoCo). Generate the HTML report with:

```text
.\gradlew.bat jacocoTestReport
```

The report is written to `app/build/reports/jacoco/test/html/index.html`.
Current totals: instruction coverage **62%**, branch coverage **42%**
(75 of 193 lines covered, 13 of 36 methods covered).

## Static analysis

Static analysis is performed with detekt 1.23.8. The detekt Gradle plugin does not run
on the local JDK 25 runtime (its bundled Kotlin compiler cannot parse that version),
so the detekt command-line interface is run on a JDK 17 runtime against the source and
test directories.

The first analysis reported 26 findings. The issues that could be fixed safely were
fixed: missing trailing newlines were restored, and over-broad `Exception` catches in
`ExpenseService` were narrowed to `DateTimeParseException`. The remaining 13 findings
were reviewed and triaged as follows:

| Rule | Count | Handling / justification |
|---|---|---|
| `InvalidPackageDeclaration` | 5 | False positives: the source folder uses a dotted name `com.example.expense`, while the package declaration itself is correct. |
| `MagicNumber` | 4 | Local literals (initial ID value, argument-count threshold, field indexes). Extracting them as constants adds little readability value here. |
| `ReturnCount` | 2 | `add` and `summary` return early with a specific validation error; this early-return style is a conventional pattern for command-line handlers. |
| `LongMethod` | 1 | `main` is a single interactive loop that stays focused on reading input and dispatching commands. |
| `TooGenericExceptionCaught` | 1 | The repository load keeps a broad catch deliberately to tolerate a corrupt or partial data file; the original exception message is now logged instead of swallowed. |

## Reflection

Using Git branches and pull requests made each feature reviewable in isolation, and
the linear commit history reads as a narrative of what was built and when. Automated
tests gave a fast safety net when changing the service and repository layers, while
the coverage report showed which branches were never exercised. Static analysis
flagged defensive and style issues that the tests did not surface on their own.
Overall, the toolchain pushed the work toward small, verifiable steps rather than a
single final upload.

## Appendix

- Repository: https://github.com/3smallpig/expense-tracker

# Java Coursework

Console exercises written from scratch while learning Java. One package per chapter,
no frameworks, no dependencies — just the JDK and a terminal.

![language: Java](docs/badges/language.svg)
![status: learning](docs/badges/status.svg)
![host: Codeberg](docs/badges/host.svg)

## Chapter 6 — Shopping Total Calculator

Reads an item name, quantity and unit price from the console, then prints a formatted
receipt line. First program I wrote using `Scanner` and `printf`.

![Terminal run of the Chapter 6 calculator showing item, quantity and total](docs/images/chapter6-run.png)

### Sample run

```text
What item would you like to buy?: Keyboard
Quantity: 2
Price per unit: 89.90
The item is: Keyboard
The quantity is: 2
The total will be: ¥179.80
```

## Requirements

- A JDK — check with `java -version`
- Nothing else. No build tool, no libraries.

## Running it

From IntelliJ: open `chapter6try.java`, click the green ▶ next to `main`.

From a terminal:

```bash
javac -d out src/chapter6/*.java
java -cp out chapter6.chapter6try
```

## Contents

| Chapter | Topic | Entry point |
| ------- | ----- | ----------- |
| 6 | Console input, arithmetic, formatted output | `chapter6.chapter6try` |

## Known limitations

Written as a learning exercise, not production code. Current gaps, listed so the next
revision has a target:

- **Money uses `double`.** Binary floating point cannot represent decimal cents exactly.
  Fine here; wrong for real payments, which need `BigDecimal` or integer sen.
- **No input validation.** Typing letters at the quantity prompt throws
  `InputMismatchException` instead of re-asking.
- **`currency` is declared but never used** — the `¥` symbol is hardcoded in the `printf`.

## Hosting

Primary remote is Codeberg (Codeberg e.V., a German non-profit). GitHub is a
submission mirror for coursework only. See [NOTES.md](NOTES.md).

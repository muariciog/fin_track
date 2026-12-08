# FinTrack

**FinTrack** (Financial Tracker) is a desktop application for recording and tracking personal expenses, built in Java with Swing and a dark theme (FlatLaf).

## Features

- **Add expenses**: amount, date (calendar picker), expense type, and description.
- **Remove expenses**: select from recorded transactions.
- **Statistics**: filter by expense type and sort by amount or date (ascending/descending), with total spend calculation.
- **Multi-language**: Español, English, Français, Italiano, and Português. A language selection dialog is shown on first launch; the choice is saved to `config/config.properties`.
- **JSON persistence**: expenses are stored in `data/expenses.json` via Gson.

## Expense types

`FOOD`, `TRANSPORT`, `HOUSING`, `UTILITIES`, `HEALTH`, `EDUCATION`, `ENTERTAINMENT`, `SHOPPING`, `OTHER`

## Tech stack and dependencies

| Dependency | Version | Purpose |
|---|---|---|
| Java Swing | — | Graphical user interface |
| [FlatLaf](https://www.formdev.com/flatlaf/) | 3.5.4 | Dark Look & Feel (`FlatDarkLaf`) |
| [Gson](https://github.com/google/gson) | 2.15.0 | JSON serialization of transactions |
| [JDatePicker](https://github.com/JDatePicker/JDatePicker) | 2.0.0 | Date picker |

Dependencies are managed with **Maven** (`pom.xml`). Requires Java 17+.

## Project structure

The project follows the **MVP** (Model-View-Presenter) pattern and the standard Maven layout:

```
FinTrack/
├── src/main/
│   ├── java/com/mguatibonza/fintrack/
│   │   ├── runner/          # Entry point (Run)
│   │   ├── presenter/       # Presentation logic (Presenter)
│   │   ├── model/           # Transaction, ExpenseManager
│   │   ├── view/
│   │   │   ├── frames/      # MainFrame
│   │   │   ├── panels/      # Navigation, add/remove expense, stats, about
│   │   │   └── dialogs/     # Initial language selection
│   │   ├── persistence/     # JSONPersistence, ConfigManager, LocalDate adapter
│   │   ├── enums/           # TransactionType, SortCriteria
│   │   └── Interfaces/      # IPresenter, IPersistence
│   └── resources/languages/ # language_{es,en,fr,it,pt}.properties (ResourceBundles)
├── config/config.properties # Selected language (git-ignored, auto-created)
├── data/expenses.json       # Persisted data (git-ignored, auto-created)
└── pom.xml                  # Maven build descriptor
```

## Running

### With Maven

```bash
# Compile and run directly
mvn compile exec:java

# Or build a runnable fat JAR and launch it
mvn package
java -jar target/fintrack-1.0.jar
```

### From IntelliJ IDEA

Open the project directory — IntelliJ will import it as a Maven project from `pom.xml`. Then run the `com.mguatibonza.fintrack.runner.Run` class.

The application reads/writes files relative to the working directory (`config/` and `data/`), so it must be run from the project root.

## Internationalization

UI texts are loaded via `ResourceBundle` from `src/main/resources/languages/`. To add a language:

1. Create `language_<code>.properties` with the same keys as the existing files.
2. Add the language to the `LANGUAGES` array in `LanguageSelectionDialog` and to `localeSetter` in `Presenter`.

## License

MIT License — Copyright (c) 2026 Mauricio Guatibonza. See [LICENSE](LICENSE).

# Expense Tracker — Android App

A Kotlin Android student project for recording and organizing daily expenses.

## Features
- Record an expense with amount (INR), reason, category, bank label and optional description.
- View transaction history grouped by month.
- View total spending and category-wise analytics.
- Manage locally stored bank-account labels (no bank integration).
- Switch between light and dark appearance.
- Generate and share a PDF expense statement.
- First-use tutorial and setup.

## Technology
Kotlin, Jetpack Compose, Material 3, Room (2.8.4), Android Studio and Gradle.
The recovered source targets API 37 and specifies minimum API 26. The About screen says 1.5, while the Gradle versionName is 1.0.

## Repository contents
- [app-debug.apk](app-debug.apk): archived Android debug build.
- [source-preview/](source-preview/): selected original Kotlin data-layer files recovered from the source archive.
- README.md: project documentation.

The source-preview is not the full buildable Android Studio project. Full source import is pending. The APK has not been compared with or rebuilt from the recovered source.

## Design
The Room database stores Expense and Bank entities. DAO interfaces provide insertion and reactive query operations. The UI observes database flows and displays the records. PDF export uses Android PdfDocument and FileProvider.

## Demonstration
Use fictional entries on a test device to demonstrate expense entry, history, analytics and statement export. No personal bank details or transactions are required.

## Known limitations / next steps
- No verified income-tracking or expense editing feature in this source version.
- PDF export is titled Monthly Expense Statement but currently receives the full expense list; monthly filtering and multi-page layout remain improvements.
- Database migration uses destructive fallback, which may erase existing records; a production version should implement migrations.
- The project has been reviewed statically; no build or device test was performed here.

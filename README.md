# Smart Medicine Tracker

A Java desktop app that keeps a record of your medicines and warns you before one runs out. Built with Swing, JDBC and SQLite.

| Dashboard | Medicine management |
|---|---|
| ![Dashboard](docs/dashboard.png) | ![Medicine list](docs/medicines.png) |
| **Low-stock alerts** | **Login** |
| ![Low stock](docs/low-stock.png) | ![Login](docs/login.png) |

## What it does
- Add, update, delete and search medicines (name, type, stock, alert level, notes)
- Flag every medicine whose stock has dropped below its own alert level
- Show totals on a dashboard
- Keep everything in a local SQLite database between runs

## How it is built
The code is split into layers, so the screens never touch SQL directly:

```
src/
  ui/      Swing screens: login, dashboard, medicines, low stock
  dao/     database access, using prepared statements throughout
  model/   User, Medicine, Reminder, IntakeLog
  setup/   creates the tables and a default user
```

The schema has four linked tables (`users`, `medicine`, `reminder`, `intake_log`) with foreign keys switched on.

## Run it
You need JDK 17 and the [SQLite JDBC driver](https://github.com/xerial/sqlite-jdbc/releases) (tested with 3.51.0.0). Put the driver in a folder called `lib/`.

Windows (PowerShell):
```powershell
javac -encoding UTF-8 -cp "lib/*" -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp "out;lib/*" setup.SetupDatabase
java -cp "out;lib/*" ui.LoginFrame
```

macOS / Linux:
```bash
javac -encoding UTF-8 -cp "lib/*" -d out $(find src -name "*.java")
java -cp "out:lib/*" setup.SetupDatabase
java -cp "out:lib/*" ui.LoginFrame
```

Sign in with `admin` / `admin`, the demo account created by the setup step.

## Known limits
- Passwords are stored as plain text. This is a local demo, so do not reuse a real password.
- The screens work with the demo user only. The tables already support several users.
- Reminder and intake tables exist, but there is no screen for them yet.

## About
Java course project, B.Tech CSE, Shri Mata Vaishno Devi University, 2025-26. Submitted as a team of three.

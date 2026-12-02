# Student Records

A simple Android CRUD app for managing student records (name, course and year level). Built with Kotlin, Jetpack Compose and Room (local SQLite database) as a team laboratory activity on Git and GitHub collaboration.

## Team

| Member | Name | Role | Feature | Branch |
|---|---|---|---|---|
| 1 | Aron O. Angeles | Team Leader / Repo Maintainer | Project setup, database, docs | `feature/setup-docs` |
| 2 | Benjamin G. Alvarado III | Developer | Create: add student screen | `feature/create` |
| 3 | Claude F. Alvarez | Developer | Read: student list and search | `feature/read` |
| 4 | Mark Christian S. Amador | Developer | Update: edit student screen | `feature/update` |
| 5 | Regie F. Apues | Developer / UI | Delete and app theme | `feature/delete` |

## Features

- Add a student with validation (name and course required, year level 1 to 5)
- View all students sorted by name, with search by name or course
- Edit an existing student
- Delete a student with a confirmation dialog
- Records are saved on the device, so they survive closing the app
- Light and dark theme

## Tech stack

- Kotlin
- Jetpack Compose
- Room (SQLite)
- Android Studio, Git and GitHub

## How to clone and run

1. Install Git and the latest stable Android Studio.
2. Clone the repository:
   ```
   git clone https://github.com/ronie-bot/StudentRecords.git
   ```
3. Open the folder in Android Studio and wait for Gradle sync to finish.
4. Create an emulator (Device Manager > Create Virtual Device) or connect a phone with USB debugging on.
5. Click **Run**.

Sample students are added the first time the app starts. To reload them, uninstall the app and run again.

## Team workflow

- Nobody pushes directly to `main`.
- Every change goes through a pull request with at least one approval.
- Commit messages use prefixes: `feat:`, `fix:`, `docs:`, `style:`, `chore:`.
# Hospital Management System — 40% Complete

This ZIP contains a Java Swing CRUD sample project (NetBeans-style), a MySQL `.sql` database file, and instructions for uploading 40% progress to GitHub.

## What's included
- `src/` — Java source files for a simple Patient CRUD using Swing and JDBC.
- `db/hms.sql` — SQL to create `hospital` database and `patients` table + sample data.
- `lib/README_ADD_JDBC.txt` — Instructions to add MySQL Connector/J to the project.
- `README_GITHUB_UPLOAD.md` — Short instructions to upload 40% progress to GitHub (what to include & commit messages).
- `DEMO_SCRIPT.txt` — Short demo video script and suggested screenshots for GitHub README.

## Quick setup
1. Install MySQL (8.x recommended). Create database and user or run the `db/hms.sql` file in MySQL.
2. Add `mysql-connector-java` JAR to the project's `Libraries` (NetBeans: Right-click project → Properties → Libraries → Add JAR/Folder).
3. Update DB connection string in `src/utils/DBConnection.java` if needed (user/password).
4. Build & run `src/Main.java` (contains `main`).

## Note
This is prepared for educational/demo use only. It's intentionally 40% complete: core CRUD and DB files exist; you can expand features (appointment module, doctor table, authentication, reports) to reach 100%.

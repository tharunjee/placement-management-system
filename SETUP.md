# Setup Guide

## Initial Setup

1. **Copy the database properties template:**
   ```bash
   cp db.properties.example db.properties
   ```

2. **Edit `db.properties` with your database credentials:**
   ```properties
   db.url=jdbc:mysql://localhost:3306/placementdb
   db.username=your_username
   db.password=your_password
   ```

3. **Create the database and tables** (see README.md for SQL scripts)

4. **Compile and run:**
   ```bash
   javac -cp "mysql-connector-j-9.5.0.jar" *.java
   java -cp ".;mysql-connector-j-9.5.0.jar" HomeUI
   ```

## Important Notes

- `db.properties` is excluded from Git for security
- Use `db.properties.example` as a template
- Never commit your actual database credentials to GitHub

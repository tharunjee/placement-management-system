# 🚀 How to Run the Application

## Simple Steps:

### 1. Make sure MySQL is running
- Start your MySQL server
- Database name: `placementdb`
- Make sure the database exists

### 2. Update Database Credentials (if needed)
- Open `db.properties` file
- Update username and password if different from:
  ```
  db.username=root
  db.password=Tharunjee@123
  ```

### 3. Compile the Code
Open terminal/command prompt in the project folder and run:
```bash
javac -cp "mysql-connector-j-9.5.0.jar" *.java
```

### 4. Run the Application
```bash
java -cp ".;mysql-connector-j-9.5.0.jar" HomeUI
```

**That's it!** The application window will open.

---

## Quick Commands (Copy & Paste):

**Windows PowerShell:**
```powershell
javac -cp "mysql-connector-j-9.5.0.jar" *.java
java -cp ".;mysql-connector-j-9.5.0.jar" HomeUI
```

**Windows CMD:**
```cmd
javac -cp "mysql-connector-j-9.5.0.jar" *.java
java -cp ".;mysql-connector-j-9.5.0.jar" HomeUI
```

**Linux/Mac:**
```bash
javac -cp "mysql-connector-j-9.5.0.jar" *.java
java -cp ".:mysql-connector-j-9.5.0.jar" HomeUI
```

---

## Troubleshooting:

**If you get "ClassNotFoundException":**
- Make sure `mysql-connector-j-9.5.0.jar` is in the same folder

**If you get database connection error:**
- Check MySQL is running
- Verify database name is `placementdb`
- Check username/password in `db.properties`

**If compilation fails:**
- Make sure Java JDK is installed
- Check all `.java` files are in the same folder

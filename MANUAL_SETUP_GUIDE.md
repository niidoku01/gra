# Manual Setup Guide for UDTMS-GRA

This guide will help you set up and run the application without Docker.

## Prerequisites Installation

### 1. Install Java 17 (JDK)

1. Go to https://adoptium.net/temurin/releases/
2. Download **JDK 17** (or later) for Windows x64
3. Run the installer
4. ✅ Check "Set JAVA_HOME variable"
5. ✅ Check "Add to PATH"
6. Click Install

**Verify Installation:**
```powershell
java -version
```
You should see: `openjdk version "17.x.x"`

### 2. Install Maven

1. Go to https://maven.apache.org/download.cgi
2. Download the **Binary zip archive** (apache-maven-x.x.x-bin.zip)
3. Extract to `C:\Program Files\Apache\maven`
4. Add to PATH:
   - Press `Win + X` → System → Advanced system settings
   - Click "Environment Variables"
   - Under "System variables", find "Path", click Edit
   - Click New, add: `C:\Program Files\Apache\maven\bin`
   - Click OK

**Verify Installation:**
```powershell
mvn -version
```
You should see Maven version info

### 3. Install PostgreSQL 15

1. Go to https://www.postgresql.org/download/windows/
2. Download the installer (Windows x86-64)
3. Run the installer:
   - Port: `5432` (default)
   - Set password: **Remember this password!** (e.g., `postgres123`)
   - Install Stack Builder: No (skip)

**Verify Installation:**
```powershell
psql --version
```
You should see: `psql (PostgreSQL) 15.x`

---

## Database Setup

### Step 1: Create Database

Open PowerShell and run:
```powershell
# Connect to PostgreSQL (enter the password you set during installation)
psql -U postgres

# In the psql prompt, run:
CREATE DATABASE udtms_gra;
\c udtms_gra
\q
```

### Step 2: Initialize Database Schema

```powershell
cd C:\Users\niido\Documents\gra
psql -U postgres -d udtms_gra -f database/init.sql
```

---

## Configure Application

### Update Database Password

Open `src/main/resources/application.yml` and update the password:

```yaml
spring:
  datasource:
    password: YOUR_POSTGRES_PASSWORD  # Change this to your actual password
```

---

## Run the Application

### Terminal 1: Start Backend (Java Spring Boot)

```powershell
cd C:\Users\niido\Documents\gra
mvn clean install
mvn spring-boot:run
```

**Wait for:** `Started UdtmsGraApplication in X seconds`

The backend will run on: **http://localhost:8080**

### Terminal 2: Start Frontend (React)

Open a **NEW PowerShell window**:

```powershell
cd C:\Users\niido\Documents\gra\frontend
npm install
npm start
```

The frontend will run on: **http://localhost:3000**

---

## Access the Application

1. **Frontend:** http://localhost:3000
2. **Backend API:** http://localhost:8080/api
3. **Swagger UI:** http://localhost:8080/swagger-ui.html

---

## Default Test Accounts

After the database is initialized, you can create users through the registration page.

---

## Troubleshooting

### Error: "Cannot connect to database"
- Ensure PostgreSQL is running: `Get-Service postgresql*`
- Check the password in `application.yml`
- Verify database exists: `psql -U postgres -l`

### Error: "Port 8080 already in use"
- Another application is using port 8080
- Kill the process or change the port in `application.yml`

### Error: "Maven build failed"
- Ensure Java 17+ is installed: `java -version`
- Check internet connection (Maven downloads dependencies)

### Frontend won't start
- Delete `node_modules` and `package-lock.json`
- Run `npm install` again
- Check Node.js version: `node -v` (should be 16+)

---

## Quick Commands Reference

**Start Backend:**
```powershell
cd C:\Users\niido\Documents\gra
mvn spring-boot:run
```

**Start Frontend:**
```powershell
cd C:\Users\niido\Documents\gra\frontend
npm start
```

**Stop Services:**
- Press `Ctrl + C` in each terminal window

---

## Next Steps After Setup

1. Open http://localhost:3000
2. Click "Register" to create an admin account
3. Log in with your credentials
4. Start using the system!

---

## Need Help?

If you encounter issues:
1. Check that all three services are running (PostgreSQL, Backend, Frontend)
2. Review error messages in terminal windows
3. Verify all installation steps were completed
4. Check firewall settings (ports 3000, 5432, 8080)

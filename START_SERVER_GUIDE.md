# 🚀 How to Start the UDTMS-GRA Server

## ⚠️ Current Issue
You're getting "ERR_CONNECTION_REFUSED" because the backend server isn't running.

## ✅ You Have
- ✓ Java 25 (OpenJDK) is installed

## ❌ You Need
- Maven (to build and run the application)
- OR Docker (to run with containers)
- PostgreSQL database (running)

## 🔧 Solution Options

### Option 1: Install Maven (Recommended)

**Download Maven:**
1. Go to: https://maven.apache.org/download.cgi
2. Download "Binary zip archive" (apache-maven-3.9.x-bin.zip)
3. Extract to: `C:\Program Files\Apache\maven`
4. Add to PATH:
   - Right-click "This PC" → Properties → Advanced System Settings
   - Click "Environment Variables"
   - Under "System Variables", find "Path" and click "Edit"
   - Click "New" and add: `C:\Program Files\Apache\maven\bin`
   - Click OK on all windows

**Verify Installation:**
```powershell
mvn --version
```

**Start the Application:**
```powershell
cd c:\Users\niido\Documents\gra
mvn spring-boot:run
```

Then open: http://localhost:8080

---

### Option 2: Install Docker Desktop (Easiest)

**Download Docker Desktop:**
1. Go to: https://www.docker.com/products/docker-desktop/
2. Download and install Docker Desktop for Windows
3. Restart your computer
4. Start Docker Desktop

**Start the Application:**
```powershell
cd c:\Users\niido\Documents\gra
docker-compose up -d
```

Wait 30 seconds, then open: http://localhost:8080

---

### Option 3: Use Chocolatey (Windows Package Manager)

**Install Chocolatey first:**
Open PowerShell as Administrator and run:
```powershell
Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
```

**Install Maven:**
```powershell
choco install maven
```

**Then start the application:**
```powershell
cd c:\Users\niido\Documents\gra
mvn spring-boot:run
```

---

### Option 4: Quick Test with PostgreSQL in Docker

If you install Docker, you can start just PostgreSQL first:

```powershell
# Start PostgreSQL only
docker run --name udtms-postgres `
  -e POSTGRES_DB=udtms_gra `
  -e POSTGRES_USER=gra_user `
  -e POSTGRES_PASSWORD=gra_password `
  -p 5432:5432 `
  -d postgres:15

# Wait 10 seconds, then run with Maven
mvn spring-boot:run
```

---

## 🎯 Recommended Steps (Choose One Path)

### Path A: Maven Only
1. Install Maven (see Option 1)
2. Install PostgreSQL separately OR use Docker for PostgreSQL only
3. Run: `mvn spring-boot:run`

### Path B: Docker (Everything in Containers)
1. Install Docker Desktop (see Option 2)
2. Run: `docker-compose up -d`
3. Everything starts automatically

### Path C: Chocolatey (Automated)
1. Install Chocolatey (see Option 3)
2. Install Maven via Chocolatey
3. Run: `mvn spring-boot:run`

---

## 📝 After Starting

Once the server starts, you'll see:
```
Started UdtmsGraApplication in X.XXX seconds
```

Then open your browser to: **http://localhost:8080**

---

## 🐛 Troubleshooting

**"mvn is not recognized"**
- Maven is not installed or not in PATH
- Follow Option 1 or Option 3 above

**"Connection refused" even after starting**
- Wait 30-60 seconds for the server to fully start
- Check for errors in the console
- Ensure port 8080 is not used by another application

**Database connection errors**
- Ensure PostgreSQL is running
- Verify credentials in application.yml match your database

**Port 8080 already in use**
```powershell
# Find what's using port 8080
Get-NetTCPConnection -LocalPort 8080

# Kill the process if needed
Stop-Process -Id <ProcessId>
```

---

## ⚡ Quick Command Reference

```powershell
# Check if server is running
Get-NetTCPConnection -LocalPort 8080

# Start with Maven
mvn spring-boot:run

# Start with Docker
docker-compose up -d

# Stop Docker
docker-compose down

# View Docker logs
docker-compose logs -f

# Check Java version
java -version

# Check Maven version
mvn --version

# Check Docker version
docker --version
```

---

## 💡 Next Steps

1. Choose and complete ONE of the installation options above
2. Start the application
3. Wait for "Started UdtmsGraApplication" message
4. Open http://localhost:8080 in your browser
5. Register an account and start using the system!

---

Need help? Check the logs in the console for specific error messages.

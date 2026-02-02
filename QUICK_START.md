# Quick Start Guide - UDTMS-GRA

This guide will help you get the Unified Digital Tax Management System up and running quickly.

## Prerequisites

Choose **ONE** of the following options:

### Option A: Docker (Easiest - Recommended)
- Docker Desktop installed
- Docker Compose installed

### Option B: Manual Setup
- Java 17 or higher
- Node.js 18 or higher
- PostgreSQL 15 or higher
- Maven 3.9+

## Quick Start with Docker (5 minutes)

1. **Open terminal and navigate to project directory**
```bash
cd c:\Users\niido\Documents\gra
```

2. **Start all services**
```bash
docker-compose up -d
```

3. **Wait for services to start (check status)**
```bash
docker-compose ps
```

4. **Access the application**
- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080/api
- **API Documentation**: http://localhost:8080/api/swagger-ui.html

5. **Create your first account**
- Go to http://localhost:3000
- Click "Register here"
- Fill in the registration form
- Login with your credentials

That's it! 🎉

## Manual Setup (15 minutes)

### Step 1: Database Setup

1. **Create database**
```bash
createdb udtms_gra
```

2. **Initialize database**
```bash
psql -d udtms_gra -f database/init.sql
```

3. **Update database credentials**
Edit `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/udtms_gra
    username: your_username
    password: your_password
```

### Step 2: Backend Setup

1. **Build backend**
```bash
mvn clean install
```

2. **Run backend**
```bash
mvn spring-boot:run
```

Backend will start on http://localhost:8080

### Step 3: Frontend Setup

1. **Install dependencies**
```bash
cd frontend
npm install
```

2. **Start development server**
```bash
npm start
```

Frontend will start on http://localhost:3000

## First Steps After Installation

### 1. Register a User
- Navigate to http://localhost:3000
- Click "Register here"
- Fill in:
  - Full Name
  - Username
  - Email
  - Password

### 2. Register as Taxpayer
- After login, go to Dashboard
- Click "Register as Taxpayer"
- Fill in taxpayer information:
  - TIN (Tax Identification Number)
  - Taxpayer Type
  - Address details

### 3. Create a Tax Filing
- Go to "New Tax Filing" from menu
- Select tax type
- Enter financial details
- System will auto-calculate tax
- Save as draft or submit

### 4. Make a Payment
- Go to "Make Payment"
- Enter payment amount
- Select payment method
- Submit payment

## Testing the System

### Sample Test Data

**Test User 1 (Taxpayer)**
```
Username: test_taxpayer
Email: taxpayer@test.com
Password: test123
```

**Test User 2 (Admin)**
```
Username: admin
Email: admin@test.com
Password: admin123
```

### Sample TIN Numbers
```
Individual: GHA0001234567
Corporation: GHA9001234567
```

## Common Issues and Solutions

### Issue: "Cannot connect to database"
**Solution**: 
- Ensure PostgreSQL is running
- Check database credentials in application.yml
- Verify database exists: `psql -l | grep udtms_gra`

### Issue: "Port 8080 already in use"
**Solution**: 
- Stop other applications using port 8080
- Or change port in application.yml: `server.port: 8081`

### Issue: "Frontend can't connect to backend"
**Solution**: 
- Ensure backend is running on port 8080
- Check browser console for CORS errors
- Verify proxy setting in frontend/package.json

### Issue: Docker containers won't start
**Solution**: 
```bash
# Stop all containers
docker-compose down

# Remove volumes
docker-compose down -v

# Rebuild and start
docker-compose up -d --build
```

## Stopping the Application

### Docker
```bash
docker-compose down
```

### Manual Setup
- Press `Ctrl+C` in both backend and frontend terminals

## Next Steps

1. **Explore the API Documentation**
   - Visit http://localhost:8080/api/swagger-ui.html
   - Try out different endpoints

2. **Create Test Data**
   - Register multiple taxpayers
   - Create various tax filings
   - Process payments

3. **Test Admin Features**
   - Create an admin user
   - Verify taxpayers
   - Monitor compliance

4. **Read Full Documentation**
   - README.md - Complete guide
   - API_DOCUMENTATION.md - API reference
   - DEPLOYMENT.md - Production deployment

## Getting Help

- Check README.md for detailed documentation
- Review API_DOCUMENTATION.md for API details
- Look at example requests in Swagger UI
- Check logs: `docker-compose logs -f`

## Quick Reference

### URLs
| Service | URL |
|---------|-----|
| Frontend | http://localhost:3000 |
| Backend API | http://localhost:8080/api |
| Swagger UI | http://localhost:8080/api/swagger-ui.html |
| Database | localhost:5432 |

### Default Credentials (Development)
| Database | Value |
|----------|-------|
| Database | udtms_gra |
| Username | gra_user |
| Password | gra_password |

### Useful Commands

**Docker:**
```bash
# View logs
docker-compose logs -f

# Restart service
docker-compose restart backend

# Stop all
docker-compose down

# Remove everything
docker-compose down -v
```

**Maven:**
```bash
# Build
mvn clean install

# Run
mvn spring-boot:run

# Test
mvn test
```

**NPM:**
```bash
# Install
npm install

# Start
npm start

# Build
npm run build

# Test
npm test
```

---

🚀 **Ready to go!** Start exploring the Unified Digital Tax Management System.

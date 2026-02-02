# UDTMS-GRA Web Access Guide

## 🌐 Web-Based Tax Management System

The UDTMS-GRA system is now fully accessible via web browser. No React build or Node.js required!

## Quick Start

### 1. Start the Application

**Option A: Using Docker (Recommended)**
```bash
docker-compose up -d
```

**Option B: Manual Start**
```bash
# Start PostgreSQL (if not using Docker)
# Then run:
mvn spring-boot:run
```

### 2. Access the Web Interface

Open your web browser and navigate to:
```
http://localhost:8080
```

That's it! The web interface is now accessible.

## 🎯 Features

### User Interface
- **Modern, Responsive Design**: Works on desktop, tablet, and mobile
- **Intuitive Navigation**: Easy-to-use menu system
- **Real-time Updates**: Live data from the backend API
- **Secure Authentication**: JWT-based login system

### Available Modules

1. **Authentication**
   - User Registration
   - Secure Login
   - Session Management

2. **Dashboard**
   - Real-time statistics
   - Total filings count
   - Payment summaries
   - Compliance status

3. **Taxpayer Registration**
   - Complete taxpayer profile creation
   - TIN management
   - Business type selection

4. **Tax Filing**
   - Create new tax filings
   - Multiple tax types (Income, VAT, Corporate, Property, Capital Gains)
   - View all filings with status
   - Submission tracking

5. **Payment Management**
   - Submit tax payments
   - Multiple payment methods
   - Payment history
   - Transaction tracking

6. **Compliance Monitoring**
   - Automated compliance checks
   - Compliance records
   - Status tracking

## 🔐 User Roles

The system supports 4 user roles:

1. **ROLE_TAXPAYER** - Standard taxpayers
2. **ROLE_TAX_OFFICER** - GRA staff members
3. **ROLE_AUDITOR** - Compliance and audit personnel
4. **ROLE_ADMIN** - System administrators

## 📝 How to Use

### First Time Setup

1. **Register an Account**
   - Click "Register" in the navigation
   - Enter username, email, and password
   - Submit registration

2. **Login**
   - Use your credentials to login
   - You'll be redirected to the dashboard

3. **Register as Taxpayer**
   - Navigate to "Taxpayer Registration"
   - Fill in your details (Name, TIN, Phone, Address)
   - Select your business type
   - Submit registration

4. **Start Filing Taxes**
   - Go to "Tax Filing"
   - Create a new filing with tax year, type, and amount
   - Submit your filing

5. **Make Payments**
   - Navigate to "Payments"
   - Enter payment amount and select method
   - Provide transaction reference
   - Submit payment

## 🔧 Configuration

### API Endpoint
The web interface automatically connects to:
- Local: `http://localhost:8080/api`
- Production: Uses the same origin as the web interface

### Database
Ensure PostgreSQL is running with these settings:
```yaml
Database: udtms_gra
Username: gra_user
Password: gra_password
Port: 5432
```

## 🚀 Deployment

### Production Deployment

1. **Build the Application**
```bash
mvn clean package -DskipTests
```

2. **Run the JAR**
```bash
java -jar target/udtms-gra-1.0.0.jar
```

3. **Access via Domain**
```
http://your-domain.com
```

### Docker Production

```bash
docker-compose -f docker-compose.yml up -d
```

## 🌐 Network Access

### Local Network Access
To access from other devices on your network:

1. Find your IP address:
```bash
# Windows
ipconfig

# Linux/Mac
ifconfig
```

2. Access from other devices:
```
http://YOUR_IP_ADDRESS:8080
```

### Internet Access
For internet access, you need to:

1. Configure port forwarding on your router (port 8080)
2. Use a static IP or dynamic DNS service
3. Consider using a reverse proxy (Nginx/Apache)
4. Enable HTTPS with SSL certificates

## 🔒 Security Notes

- Change default JWT secret in production
- Use HTTPS in production environments
- Change default database credentials
- Implement rate limiting for production
- Regular security audits recommended

## 📱 Mobile Access

The interface is fully responsive and works on:
- Smartphones (iOS, Android)
- Tablets
- Desktop browsers
- All modern browsers (Chrome, Firefox, Safari, Edge)

## 🐛 Troubleshooting

### Cannot Access Web Interface
- Check if Spring Boot is running: `http://localhost:8080/api/auth/login`
- Verify port 8080 is not blocked by firewall
- Check application logs

### API Connection Errors
- Verify backend is running
- Check browser console for errors
- Ensure CORS is properly configured

### Login Issues
- Check database connection
- Verify user exists in database
- Check JWT configuration

## 📊 API Documentation

Access Swagger UI for API documentation:
```
http://localhost:8080/swagger-ui.html
```

## 🆘 Support

For issues and questions:
1. Check application logs
2. Review API documentation
3. Verify database connectivity
4. Check network configuration

## 📄 License

Copyright © 2026 Ghana Revenue Authority. All rights reserved.

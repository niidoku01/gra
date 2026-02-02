# UDTMS-GRA - Unified Digital Tax Management System

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.1-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Web Based](https://img.shields.io/badge/Web-HTML5%2FJS-blue.svg)](https://developer.mozilla.org/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue.svg)](https://www.postgresql.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 🌐 Web-Based Tax Management System

The Unified Digital Tax Management System (UDTMS-GRA) is a comprehensive enterprise solution designed for the Ghana Revenue Authority (GRA) to modernize and streamline tax administration operations. 

**NEW: Fully Web-Accessible Interface** - No React build required! Access the complete system through your web browser at `http://localhost:8080`

## ⚡ Quick Start

### Fastest Way to Get Started

1. **Start with Docker:**
```bash
docker-compose up -d
```

2. **Open Your Browser:**
```
http://localhost:8080
```

That's it! The web interface is ready to use.

### Manual Start

```bash
# Ensure PostgreSQL is running, then:
mvn spring-boot:run

# Access at http://localhost:8080
```

## Features

### Core Functionality

- **🌐 Modern Web Interface**
  - Fully web-accessible via browser
  - Responsive design (mobile, tablet, desktop)
  - No installation required
  - Real-time updates

- **Online Taxpayer Registration and Verification**
  - Digital taxpayer registration with TIN management
  - Multi-level verification workflow
  - Support for multiple taxpayer types (Individual, Corporation, Partnership, etc.)

- **Electronic Tax Filing**
  - Multiple tax types support (Income Tax, VAT, Corporate Tax, Property, Capital Gains)
  - Automated tax calculations
  - Draft and submit workflow
  - Filing history and tracking

- **Electronic Payment Processing**
  - Multiple payment methods (Bank Transfer, Mobile Money, Credit Card, Cash)
  - Real-time payment processing
  - Payment receipts and transaction tracking
  - Payment history and reconciliation

- **Automated Compliance Monitoring**
  - Real-time compliance checks
  - Automated risk scoring
  - Non-compliance detection and alerts
  - Compliance history tracking

- **Audit and Reporting Dashboards**
  - Comprehensive taxpayer dashboard
  - Real-time statistics and analytics
  - Activity tracking
  - Reporting capabilities

- **User Authentication and Role Management**
  - JWT-based authentication
  - Role-based access control (RBAC)
  - User roles: Taxpayer, Tax Officer, Auditor, Admin
  - Secure session management

## Technology Stack

### Backend
- **Language**: Java 17
- **Framework**: Spring Boot 3.2.1
- **Security**: Spring Security with JWT
- **Database**: PostgreSQL 15
- **ORM**: Spring Data JPA / Hibernate
- **API Documentation**: Swagger/OpenAPI
- **Build Tool**: Maven

### Frontend
- **Framework**: React 18.2.0
- **Routing**: React Router DOM
- **HTTP Client**: Axios
- **Charts**: Recharts
- **Styling**: CSS3

### DevOps
- **Containerization**: Docker
- **Orchestration**: Docker Compose
- **Web Server**: Nginx (for frontend)
- **Version Control**: Git

## Project Structure

```
udtms-gra/
├── src/main/java/com/gra/udtms/
│   ├── controller/          # REST API Controllers
│   ├── service/             # Business Logic Layer
│   ├── repository/          # Data Access Layer
│   ├── entity/              # JPA Entities
│   ├── dto/                 # Data Transfer Objects
│   ├── security/            # Security Configuration
│   └── UdtmsGraApplication.java
├── src/main/resources/
│   ├── application.yml      # Main configuration
│   ├── application-dev.yml  # Development config
│   └── application-prod.yml # Production config
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/      # React Components
│   │   │   ├── Auth/        # Authentication
│   │   │   ├── Dashboard/   # Dashboard views
│   │   │   ├── Filing/      # Tax filing
│   │   │   ├── Payment/     # Payment processing
│   │   │   ├── Compliance/  # Compliance monitoring
│   │   │   ├── Admin/       # Admin features
│   │   │   └── Layout/      # Layout components
│   │   ├── context/         # React Context
│   │   ├── services/        # API Services
│   │   ├── App.js
│   │   └── index.js
│   ├── package.json
│   └── Dockerfile
├── database/
│   └── init.sql             # Database initialization
├── docker-compose.yml       # Docker orchestration
├── Dockerfile               # Backend Docker image
├── pom.xml                  # Maven configuration
└── README.md
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Node.js 18 or higher
- PostgreSQL 15 or higher
- Maven 3.9+
- Docker and Docker Compose (optional)

### Installation

#### Option 1: Manual Setup

**1. Clone the repository**
```bash
git clone https://github.com/yourusername/udtms-gra.git
cd udtms-gra
```

**2. Setup PostgreSQL Database**
```bash
createdb udtms_gra
psql -d udtms_gra -f database/init.sql
```

**3. Configure application**
Edit `src/main/resources/application.yml` and update database credentials:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/udtms_gra
    username: your_username
    password: your_password
```

**4. Build and run backend**
```bash
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

**5. Setup and run frontend**
```bash
cd frontend
npm install
npm start
```

The frontend will start on `http://localhost:3000`

#### Option 2: Docker Setup

**1. Clone the repository**
```bash
git clone https://github.com/yourusername/udtms-gra.git
cd udtms-gra
```

**2. Set environment variables (optional)**
```bash
export JWT_SECRET=your_jwt_secret_key_here
```

**3. Start all services**
```bash
docker-compose up -d
```

This will start:
- PostgreSQL on port 5432
- Backend API on port 8080
- Frontend on port 3000

**4. Check service status**
```bash
docker-compose ps
```

**5. View logs**
```bash
docker-compose logs -f
```

## API Documentation

Once the backend is running, access the API documentation at:
- Swagger UI: `http://localhost:8080/api/swagger-ui.html`
- API Docs JSON: `http://localhost:8080/api/v3/api-docs`

### Key API Endpoints

#### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

#### Taxpayer Management
- `POST /api/taxpayer/register` - Register taxpayer profile
- `GET /api/taxpayer/profile` - Get current taxpayer profile
- `GET /api/taxpayer/{id}` - Get taxpayer by ID
- `GET /api/taxpayer/tin/{tin}` - Get taxpayer by TIN
- `PUT /api/taxpayer/{id}/verification-status` - Update verification status

#### Tax Filing
- `POST /api/filing/create` - Create new tax filing
- `POST /api/filing/{id}/submit` - Submit tax filing
- `GET /api/filing/{id}` - Get filing details
- `GET /api/filing/taxpayer/{taxpayerId}` - Get filings by taxpayer
- `GET /api/filing/status/{status}` - Get filings by status
- `GET /api/filing/overdue` - Get overdue filings

#### Payment
- `POST /api/payment/create` - Create payment
- `POST /api/payment/{id}/process` - Process payment
- `GET /api/payment/taxpayer/{taxpayerId}` - Get taxpayer payments
- `GET /api/payment/taxpayer/{taxpayerId}/total` - Get total payments

#### Compliance
- `POST /api/compliance/check/{taxpayerId}` - Perform compliance check
- `GET /api/compliance/taxpayer/{taxpayerId}` - Get compliance records
- `GET /api/compliance/non-compliant` - Get non-compliant taxpayers

## User Roles and Permissions

### Taxpayer (ROLE_TAXPAYER)
- Register taxpayer profile
- Create and submit tax filings
- Make payments
- View own filing and payment history

### Tax Officer (ROLE_TAX_OFFICER)
- View all taxpayers and filings
- Update filing status
- Perform compliance checks
- Access officer dashboard

### Auditor (ROLE_AUDITOR)
- Access compliance monitoring
- View audit reports
- Perform detailed compliance checks

### Admin (ROLE_ADMIN)
- Full system access
- User and role management
- Taxpayer verification
- System configuration

## Development

### Running Tests

**Backend**
```bash
mvn test
```

**Frontend**
```bash
cd frontend
npm test
```

### Code Style

**Backend**: Follow Java code conventions and use provided Maven checkstyle
**Frontend**: ESLint configuration included

### Building for Production

**Backend**
```bash
mvn clean package -DskipTests
```

**Frontend**
```bash
cd frontend
npm run build
```

## Deployment

### Production Deployment with Docker

1. Build images:
```bash
docker-compose build
```

2. Start services:
```bash
docker-compose up -d
```

3. Configure reverse proxy (Nginx/Apache) for SSL/TLS

### Environment Variables

Set these in production:
```bash
DATABASE_URL=jdbc:postgresql://your-db-host:5432/udtms_gra
DATABASE_USERNAME=your_username
DATABASE_PASSWORD=your_secure_password
JWT_SECRET=your_256_bit_secret_key
PORT=8080
```

## Security Considerations

- Change default JWT secret key in production
- Use strong database passwords
- Enable HTTPS in production
- Regular security updates
- Implement rate limiting
- Enable audit logging
- Regular backups

## Performance Optimization

- Database indexing on frequently queried columns
- Connection pooling configured
- Caching for static data
- Frontend code splitting
- Image optimization
- Lazy loading for routes

## Troubleshooting

### Common Issues

**Database Connection Error**
- Verify PostgreSQL is running
- Check database credentials in application.yml
- Ensure database exists

**Port Already in Use**
- Change port in application.yml (backend)
- Change port in package.json (frontend)

**JWT Token Invalid**
- Check JWT_SECRET configuration
- Verify token expiration time

## Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support, email support@gra.gov.gh or create an issue in the repository.

## Acknowledgments

- Ghana Revenue Authority (GRA)
- Spring Boot Team
- React Team
- Open Source Community

## Roadmap

- [ ] Mobile application (iOS/Android)
- [ ] Advanced analytics and reporting
- [ ] AI-powered fraud detection
- [ ] Integration with national identification systems
- [ ] Multilingual support
- [ ] Document management system
- [ ] Taxpayer self-service portal enhancements
- [ ] Real-time notifications (Email/SMS)
- [ ] Bulk operations for tax officers
- [ ] Export to Excel/PDF features

## Project Status

**Current Version**: 1.0.0  
**Status**: Production Ready  
**Last Updated**: January 2026

---

Built with ❤️ for Ghana Revenue Authority

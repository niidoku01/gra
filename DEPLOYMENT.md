# Deployment Guide - UDTMS-GRA

## Prerequisites

- Docker 20.10+
- Docker Compose 2.0+
- PostgreSQL 15+ (if not using Docker)
- Java 17+ (if running manually)
- Node.js 18+ (if running manually)

## Production Deployment

### Using Docker Compose (Recommended)

1. **Clone the repository**
```bash
git clone https://github.com/yourusername/udtms-gra.git
cd udtms-gra
```

2. **Create environment file**
```bash
cat > .env << EOF
# Database Configuration
POSTGRES_DB=udtms_gra
POSTGRES_USER=gra_admin
POSTGRES_PASSWORD=YourSecurePasswordHere123!

# Application Configuration
JWT_SECRET=YourVeryLongSecretKeyForJWTTokenGenerationMustBeAtLeast256BitsLong
PORT=8080

# Spring Profile
SPRING_PROFILES_ACTIVE=prod
EOF
```

3. **Update production configuration**
Edit `src/main/resources/application-prod.yml`:
```yaml
spring:
  datasource:
    url: ${DATABASE_URL}
    username: ${DATABASE_USERNAME}
    password: ${DATABASE_PASSWORD}
```

4. **Build and start services**
```bash
docker-compose up -d --build
```

5. **Verify deployment**
```bash
docker-compose ps
docker-compose logs -f
```

6. **Access the application**
- Frontend: http://your-domain:3000
- Backend API: http://your-domain:8080/api
- API Documentation: http://your-domain:8080/api/swagger-ui.html

### Manual Deployment

#### Backend Deployment

1. **Build the application**
```bash
mvn clean package -DskipTests
```

2. **Run the JAR file**
```bash
java -jar target/udtms-gra-1.0.0.jar \
  --spring.profiles.active=prod \
  --server.port=8080
```

#### Frontend Deployment

1. **Build for production**
```bash
cd frontend
npm run build
```

2. **Serve with Nginx**
```nginx
server {
    listen 80;
    server_name your-domain.com;
    root /var/www/udtms-frontend/build;
    index index.html;

    location / {
        try_files $uri $uri/ /index.html;
    }

    location /api {
        proxy_pass http://localhost:8080/api;
        proxy_http_version 1.1;
        proxy_set_header Upgrade $http_upgrade;
        proxy_set_header Connection 'upgrade';
        proxy_set_header Host $host;
        proxy_cache_bypass $http_upgrade;
    }
}
```

## SSL/TLS Configuration

### Using Let's Encrypt

1. **Install Certbot**
```bash
sudo apt-get update
sudo apt-get install certbot python3-certbot-nginx
```

2. **Obtain SSL certificate**
```bash
sudo certbot --nginx -d your-domain.com -d www.your-domain.com
```

3. **Auto-renewal**
```bash
sudo certbot renew --dry-run
```

## Database Backup and Restore

### Backup

```bash
docker exec udtms-postgres pg_dump -U gra_admin udtms_gra > backup_$(date +%Y%m%d_%H%M%S).sql
```

### Restore

```bash
docker exec -i udtms-postgres psql -U gra_admin udtms_gra < backup.sql
```

## Monitoring and Logging

### View Docker logs

```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f backend
docker-compose logs -f frontend
docker-compose logs -f postgres
```

### Application logs location

- Backend: `/app/logs/` (inside container)
- Frontend: Nginx access and error logs

### Health Checks

```bash
# Backend health
curl http://localhost:8080/api/actuator/health

# Database health
docker exec udtms-postgres pg_isready -U gra_admin
```

## Performance Tuning

### Backend (application.yml)

```yaml
server:
  tomcat:
    max-threads: 200
    min-spare-threads: 10
    connection-timeout: 20000

spring:
  datasource:
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5
      connection-timeout: 30000
```

### Database

```sql
-- Increase connection limit
ALTER SYSTEM SET max_connections = 200;

-- Optimize memory
ALTER SYSTEM SET shared_buffers = '256MB';
ALTER SYSTEM SET effective_cache_size = '1GB';
```

## Scaling

### Horizontal Scaling

Use load balancer (Nginx/HAProxy) with multiple backend instances:

```yaml
# docker-compose-scale.yml
services:
  backend:
    scale: 3
```

```bash
docker-compose -f docker-compose-scale.yml up -d --scale backend=3
```

### Database Replication

For high availability, configure PostgreSQL replication:
- Master-slave setup
- Read replicas for queries
- Automatic failover

## Security Checklist

- [ ] Change default passwords
- [ ] Use strong JWT secret (256+ bits)
- [ ] Enable HTTPS/SSL
- [ ] Configure firewall rules
- [ ] Regular security updates
- [ ] Enable audit logging
- [ ] Implement rate limiting
- [ ] Regular backups
- [ ] Monitor for vulnerabilities
- [ ] Secure environment variables

## Troubleshooting

### Container won't start

```bash
# Check logs
docker-compose logs backend

# Rebuild image
docker-compose build --no-cache backend
docker-compose up -d
```

### Database connection issues

```bash
# Check database is running
docker-compose ps postgres

# Test connection
docker exec -it udtms-postgres psql -U gra_admin -d udtms_gra
```

### Frontend can't reach backend

- Check proxy configuration in nginx.conf
- Verify backend is accessible
- Check CORS configuration

## Maintenance

### Update application

```bash
# Pull latest code
git pull origin main

# Rebuild and restart
docker-compose down
docker-compose up -d --build
```

### Database maintenance

```bash
# Vacuum database
docker exec udtms-postgres psql -U gra_admin -d udtms_gra -c "VACUUM ANALYZE;"

# Reindex
docker exec udtms-postgres psql -U gra_admin -d udtms_gra -c "REINDEX DATABASE udtms_gra;"
```

## Rollback Strategy

1. Keep previous Docker images
2. Tag releases properly
3. Maintain database backups before updates
4. Test rollback procedure

```bash
# Rollback to previous version
docker-compose down
git checkout v1.0.0
docker-compose up -d --build
```

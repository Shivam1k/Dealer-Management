# Deployment Guide

## 🚀 Quick Deploy

### Prerequisites
- Docker & Docker Compose installed
- Java 17+ (for local builds)
- Maven 3.6+

### One-Click Deployment
```bash
.\deploy.bat
```

## 🐳 Docker Deployment

### Build & Run
```bash
# Build JAR
mvn clean package

# Build & start with Docker Compose
docker-compose up -d
```

### Access Application
- **API**: http://localhost:8083/api
- **Swagger**: http://localhost:8083/swagger-ui.html
- **Health Check**: http://localhost:8083/actuator/health

## ☁️ Cloud Deployment

### Heroku
```bash
# Install Heroku CLI
heroku create dealer-management-app
heroku addons:create heroku-postgresql:hobby-dev
git push heroku main
```

### AWS ECS/Fargate
```bash
# Build and push to ECR
docker build -t dealer-management .
docker tag dealer-management:latest <account>.dkr.ecr.region.amazonaws.com/dealer-management:latest
docker push <account>.dkr.ecr.region.amazonaws.com/dealer-management:latest
```

### Railway
```bash
# Connect GitHub repo to Railway
# Set environment variables:
# - DATABASE_URL
# - JWT_SECRET
```

## 🔧 Environment Variables

### Required for Production
```bash
DATABASE_URL=jdbc:postgresql://host:5432/dealerdb
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=your_password
JWT_SECRET=your_secure_secret_key
PORT=8083
```

## 📊 Monitoring

### Health Endpoints
- `/actuator/health` - Application health
- `/actuator/info` - Application info
- `/actuator/metrics` - Application metrics

### Database Monitoring
```sql
-- Check active connections
SELECT * FROM pg_stat_activity;

-- Check table sizes
SELECT schemaname,tablename,attname,n_distinct,correlation FROM pg_stats;
```

## 🔒 Security Checklist

- [ ] Change default JWT secret
- [ ] Use environment variables for sensitive data
- [ ] Enable HTTPS in production
- [ ] Configure proper CORS origins
- [ ] Set up database connection pooling
- [ ] Enable request rate limiting

## 📝 Logs

### View Application Logs
```bash
docker-compose logs -f app
```

### View Database Logs
```bash
docker-compose logs -f postgres
```
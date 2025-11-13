# Dealer & Vehicle Management API

## Overview
Spring Boot application for managing dealers, vehicles, and payment processing with JWT authentication.

## Features
- CRUD operations for Dealers and Vehicles
- Premium dealer vehicle filtering
- Payment gateway simulation with async processing
- JWT authentication for payment endpoints
- Swagger API documentation

## Setup

### Prerequisites
- Java 17+
- Maven 3.6+
- PostgreSQL 12+

### Database Setup
1. Create PostgreSQL database:
```sql
CREATE DATABASE dealerdb;
```

2. Update `application.yml` with your database credentials

### Running the Application
```bash
mvn spring-boot:run
```

## API Endpoints

### Dealers
- GET `/api/dealers` - Get all dealers
- GET `/api/dealers/{id}` - Get dealer by ID
- POST `/api/dealers` - Create dealer
- PUT `/api/dealers/{id}` - Update dealer
- DELETE `/api/dealers/{id}` - Delete dealer

### Vehicles
- GET `/api/vehicles` - Get all vehicles
- GET `/api/vehicles/{id}` - Get vehicle by ID
- POST `/api/vehicles` - Create vehicle
- PUT `/api/vehicles/{id}` - Update vehicle
- DELETE `/api/vehicles/{id}` - Delete vehicle
- GET `/api/vehicles/dealer/{dealerId}` - Get vehicles by dealer
- GET `/api/vehicles/premium-dealers` - Get vehicles from premium dealers only

### Authentication
- POST `/api/auth/login` - Login (username: admin, password: password)

### Payment (Requires JWT)
- POST `/api/payment/initiate` - Initiate payment

## Sample Requests

### Create Dealer
```json
POST /api/dealers
{
  "name": "ABC Motors",
  "email": "abc@motors.com",
  "subscriptionType": "PREMIUM"
}
```

### Create Vehicle
```json
POST /api/vehicles
{
  "dealerId": 1,
  "model": "Toyota Camry",
  "price": 25000.00,
  "status": "AVAILABLE"
}
```

### Initiate Payment
```json
POST /api/payment/initiate
Authorization: Bearer <jwt-token>
{
  "dealerId": 1,
  "amount": 1000.00,
  "method": "UPI"
}
```

## Documentation
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs
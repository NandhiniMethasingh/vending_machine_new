# Vending Machine Dashboard API

A secure Spring Boot REST API for vending machine dashboard operations.

## Features

- **Secure Authentication**: JWT-based authentication with Spring Security
- **Vending Dashboard**: Get items, quantities, and pricing for specific vending machines
- **Input Validation**: Comprehensive request validation
- **Error Handling**: Centralized exception handling
- **Logging**: Structured logging for monitoring and debugging
- **Database Integration**: MySQL with JPA/Hibernate
- **API Documentation**: OpenAPI 3.0 with Swagger

## API Endpoints

### Vending Dashboard

#### Get Machine Items
```
GET /api/v1/dashboard/machine/{machineId}
```

**Headers:**
- `Authorization: Bearer <JWT_TOKEN>`

**Response:**
```json
{
  "success": true,
  "message": "Items retrieved successfully",
  "data": {
    "items": [
      {
        "itemId": 1,
        "itemName": "Coke",
        "itemDescription": "Refreshing cola drink",
        "itemImageUrl": "http://example.com/coke.jpg",
        "itemCategory": 5,
        "quantity": 8,
        "price": 25.50
      }
    ],
    "machineId": 1,
    "message": "Items retrieved successfully"
  },
  "timestamp": "2024-01-07T10:30:00"
}
```

#### Health Check
```
GET /api/v1/dashboard/health
```

## Database Schema

The API uses the following key tables:
- `tb_vm_row_item` - Machine-item mappings
- `tb_items_mtr` - Item details
- `tb_vm_row_stock` - Stock quantities
- `tb_rate_card_mtr` - Pricing information
- `tb_vm_location_mapping` - Machine locations

## Security

- JWT authentication with configurable expiration
- Password encryption with BCrypt
- CORS configuration for cross-origin requests
- Input validation and SQL injection prevention

## Configuration

### Environment Variables
```bash
DB_USERNAME=vending_user
DB_PASSWORD=vending_password
JWT_SECRET=mySecretKey123456789012345678901234567890
```

### Database Setup
```sql
-- Create database
CREATE DATABASE vending_machine;

-- Import schema from schema.sql
```

## Running the Application

### Using Maven
```bash
mvn clean install
mvn spring-boot:run
```

### Using Java
```bash
mvn clean package
java -jar target/vending-machine-api-1.0.0.jar
```

## API Documentation

Swagger UI available at: `http://localhost:8080/swagger-ui.html`

## Monitoring

- Health endpoint: `/api/v1/dashboard/health`
- Actuator endpoints: `/actuator/health`, `/actuator/info`, `/actuator/metrics`
- Application logs: `logs/vending-api.log`

## Error Response Format

```json
{
  "success": false,
  "message": "Error description",
  "errorCode": "ERROR_CODE",
  "timestamp": "2024-01-07T10:30:00"
}
```

## Technology Stack

- **Spring Boot 3.2.0**
- **Spring Security 6**
- **Spring Data JPA**
- **MySQL 8**
- **JWT (io.jsonwebtoken)**
- **Maven**
- **Java 17**

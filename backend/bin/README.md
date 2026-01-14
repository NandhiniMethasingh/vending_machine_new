# Vending Machine Backend API

A production-ready Spring Boot REST API for vending machine operations with complete CQRS architecture.

## Features

- **Complete CQRS Architecture**: Separate read and write models for optimal performance
- **Secure Authentication**: JWT-based authentication with Spring Security
- **Vending Dashboard**: Optimized read queries for machine items, quantities, and pricing
- **Cart Management**: Full cart lifecycle with CQRS separation
- **Order Management**: Complete order processing with read/write separation
- **Payment Processing**: Comprehensive payment handling with retry logic
- **Input Validation**: Comprehensive request validation with Bean Validation
- **Error Handling**: Centralized exception handling with structured responses
- **Logging**: Structured logging for monitoring and debugging
- **Database Integration**: MySQL with JPA/Hibernate for writes, JDBC for reads
- **API Documentation**: OpenAPI 3.0 with Swagger UI

## Architecture Overview

### CQRS Implementation
- **Read Models**: JDBC with native SQL and DTO projections for performance
- **Write Models**: JPA entities for transactional integrity
- **Separation**: Dedicated services and repositories for read/write operations
- **Scalability**: Read and write can be scaled independently

### Domain Separation
- **Authentication**: Simple CRUD pattern (optimized for security)
- **Vending Dashboard**: Pure CQRS with complex joins
- **Cart Management**: Complete CQRS with read/write separation
- **Order Management**: CQRS with transactional writes and optimized reads
- **Payment Management**: CQRS with retry logic and failure handling

## API Endpoints

### Authentication
- `POST /auth/login` - User authentication
- `GET /auth/health` - Health check

### Cart Management (CQRS)
- `POST /cart/create` - Create cart (Write)
- `GET /cart` - Get cart (Read)
- `POST /cart/items` - Update items (Write)
- `DELETE /cart/items` - Remove items (Write)
- `POST /cart/checkout` - Checkout (Write)

### Order Management (CQRS)
- `POST /orders` - Create order (Write)
- `GET /orders/{id}` - Get order (Read)
- `GET /orders/session/{sessionId}` - Get by session (Read)
- `GET /orders/machine/{vmMchId}` - Get by machine (Read)
- `PUT /orders/{id}/status` - Update status (Write)
- `DELETE /orders/{id}` - Delete order (Write)

### Payment Management (CQRS)
- `POST /payments` - Create payment (Write)
- `GET /payments/{id}` - Get payment (Read)
- `GET /payments/session/{sessionId}` - Get by session (Read)
- `GET /payments/order/{orderId}` - Get by order (Read)
- `PUT /payments/{id}/status` - Update status (Write)
- `POST /payments/{id}/refund` - Process refund (Write)

### Vending Dashboard (CQRS Read Model)
- `GET /dashboard/machine/{machineId}` - Get machine items (Read)
- `GET /dashboard/health` - Health check (Read)

## Database Schema

The API uses following key tables:
- `tb_vending_machines` - Vending machine details
- `tb_vm_location` - Machine locations
- `tb_vm_location_mapping` - Machine-location mappings
- `tb_vm_row_item` - Machine-item mappings
- `tb_vm_row_stock` - Stock quantities
- `tb_items_mtr` - Item details
- `tb_rate_card_mtr` - Pricing information
- `tb_cart` - Shopping carts
- `tb_cart_items` - Cart items
- `tb_orders` - Orders
- `tb_order_items` - Order items
- `tb_payments` - Payment transactions
- `tb_user` - User accounts

## Security

- JWT authentication with configurable expiration
- Password encryption with BCrypt
- CORS configuration for cross-origin requests
- Input validation and SQL injection prevention
- Role-based access control

## Configuration

### Environment Variables
```bash
DB_USERNAME=vending_user
DB_PASSWORD=vending_password
DB_URL=jdbc:mysql://localhost:3306/vending_machine
JWT_SECRET=mySecretKey123456789012345678901234567890
```

### Database Setup
```sql
-- Create database
CREATE DATABASE vending_machine;

-- Import schema from schema.sql
```

## Running Application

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

Complete API documentation: [api.md](api.md)

## Monitoring

- Health endpoints: `/auth/health`, `/dashboard/health`
- Application logs: `logs/vending-api.log`
- Structured error responses with error codes

## Performance Features

- **Read Optimization**: Native SQL with DTO projections
- **Connection Pooling**: Optimized database connections
- **Caching Ready**: DTOs designed for caching layers
- **Scalability**: Independent read/write scaling
- **Database Indexes**: Optimized query performance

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
- **Spring JDBC**
- **MySQL 8**
- **JWT (io.jsonwebtoken)**
- **Maven**
- **Java 17**

## Development

### Project Structure
```
src/main/java/com/vending/
├── controller/          # REST controllers
├── service/            # CQRS services (read/write)
├── repository/         # CQRS repositories (JPA/JDBC)
├── entity/            # JPA entities (write model)
├── dto/              # DTOs (read model)
├── security/          # Security configuration
└── exception/        # Exception handling
```

### CQRS Pattern
- **Read Services**: `@Transactional(readOnly = true)` with JDBC repositories
- **Write Services**: `@Transactional` with JPA repositories
- **Read DTOs**: Optimized for queries and caching
- **Write Entities**: Full JPA entities with relationships

## Production Considerations

- **Read Replicas**: Configure for dashboard queries
- **Caching**: Implement Redis for frequently accessed data
- **Rate Limiting**: Configure for API protection
- **Monitoring**: Set up application monitoring
- **Backup**: Regular database backups
- **Load Balancing**: Multiple instances for scalability

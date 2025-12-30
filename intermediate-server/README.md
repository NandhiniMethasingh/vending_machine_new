# Secure Spring Cloud Gateway

A production-ready Spring Cloud Gateway with environment-based configuration and read-only runtime behavior.

## Features

- **Environment-based Configuration**: All settings loaded from environment variables
- **MySQL Database**: Persistent route storage with MySQL
- **Automatic Route Refresh**: Scheduled route updates from database
- **Read-only Runtime**: No REST APIs for route management at runtime
- **Production-safe**: Secure configuration with minimal attack surface

## Configuration

All configuration is done via environment variables. See `.env.example` for reference:

```bash
# Copy the example file
cp .env.example .env

# Edit with your values
SERVER_PORT=8080
DB_URL=jdbc:mysql://localhost:3306/gatewaydb
DB_USERNAME=root
DB_PASSWORD=root
FRONTEND_URL=http://localhost:3000
```

## Database Setup

Create the MySQL database:

```sql
CREATE DATABASE IF NOT EXISTS gatewaydb;
```

## Route Management

Routes are managed only via SQL commands:

```sql
-- Add a new route
INSERT INTO gateway_routes (route_id, path_pattern, target_uri, strip_prefix_count, enabled, description, http_method) 
VALUES ('user-service', '/api/users/**', 'http://user-service:8081', 1, true, 'User management service', 'ALL');

-- List all routes
SELECT * FROM gateway_routes;

-- Update a route
UPDATE gateway_routes SET target_uri = 'http://new-user-service:8081' WHERE route_id = 'user-service';

-- Disable a route
UPDATE gateway_routes SET enabled = false WHERE route_id = 'user-service';

-- Delete a route
DELETE FROM gateway_routes WHERE route_id = 'user-service';
```

## Running the Application

```bash
# With Maven
mvn spring-boot:run

# With environment file
export $(cat .env | xargs) && mvn spring-boot:run

# Or set environment variables individually
export SERVER_PORT=8080
export DB_URL=jdbc:mysql://localhost:3306/gatewaydb
export DB_USERNAME=root
export DB_PASSWORD=root
mvn spring-boot:run
```

## Architecture

- **Gateway Routes**: Stored in MySQL `gateway_routes` table
- **Automatic Refresh**: Routes reload every 30 seconds (configurable)
- **Frontend Route**: Default route to frontend application
- **Health Check**: Actuator health endpoint at `/actuator/health`
- **Read-only**: No runtime REST APIs for route management

## Security

- No route management endpoints exposed
- Minimal actuator endpoints (health, info only)
- Environment-based configuration
- Database credentials not hardcoded
- Production-ready logging levels

## Testing

See `test.http` for example requests and SQL commands.

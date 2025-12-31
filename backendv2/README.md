# Vending Machine Backend API

## Overview
This Spring Boot application implements the temporary user management API for vending machine commerce system.

## API Endpoints

### 1. Register Temporary User
**POST** `/api/v1/temp-user/register`

Creates a temporary user session for vending machine access.

**Request Body:**
```json
{
  "name": "John",
  "email": "john@mail.com",
  "machineSerial": "VM-CHN-001"
}
```

**Response:**
```json
{
  "sessionId": "sess_9f8a2c",
  "userType": "TEMP",
  "machineId": 12,
  "redirect": "/machines/12/products"
}
```

### 2. Validate Existing Session
**GET** `/api/v1/temp-user/validate/{sessionId}`

Checks if a temporary session exists and is valid.

**Response (Valid Session):**
```json
{
  "valid": true,
  "name": "John",
  "sessionId": "sess_9f8a2c"
}
```

**Response (Invalid Session):**
```json
{
  "valid": false,
  "name": null,
  "sessionId": null
}
```

## Database Schema
The application uses the following tables:
- `tb_temp_users` - Stores temporary user sessions
- `tb_vending_machines` - Stores vending machine information

## Running the Application

1. **Prerequisites:**
   - Java 17+
   - MySQL database
   - Maven

2. **Database Setup:**
   - Create database `vending_machine`
   - Run the schema.sql and data.sql files

3. **Run Application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Access API:**
   - Base URL: `http://localhost:8080`

## Testing
Use the provided `test.http` file or any API client to test the endpoints.

## Error Handling
The API includes comprehensive error handling:
- Validation errors return 400 with field-specific messages
- Runtime errors return 400 with error details
- Unexpected errors return 500 with generic error message

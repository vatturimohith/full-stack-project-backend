# FarmNexus Backend - Java Spring Boot with JWT Authentication

A secure, production-ready Spring Boot backend for the FarmNexus farming awareness platform featuring JWT-based authentication, role-based access control, and RESTful APIs.

## Features

- **JWT Authentication**: Secure token-based authentication with JJWT library
- **Role-Based Access Control**: Support for Admin, Farmer, Expert, and Public roles
- **Spring Security**: Integrated security layer with custom authentication filters
- **H2 Database**: In-memory database for development (easily configurable for production databases)
- **Password Encryption**: Bcrypt password hashing for secure storage
- **CORS Support**: Configured CORS for frontend integration
- **Input Validation**: Comprehensive validation of user inputs
- **Error Handling**: Centralized error response handling

## Tech Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Security**: Spring Security 6.x + JJWT
- **Database**: H2 Database (configurable)
- **Build Tool**: Maven
- **JWT Library**: JJWT 0.12.3

## Project Structure

```
backend-java/
├── pom.xml                                          # Maven configuration
├── src/main/
│   ├── java/com/farmnexus/
│   │   ├── FarmNexusApplication.java               # Main Spring Boot application
│   │   ├── model/
│   │   │   ├── User.java                           # User entity
│   │   │   └── UserRole.java                       # User role enum
│   │   ├── dto/
│   │   │   ├── LoginRequest.java                   # Login DTO
│   │   │   ├── RegisterRequest.java                # Register DTO
│   │   │   ├── UserResponse.java                   # User response DTO
│   │   │   └── ErrorResponse.java                  # Error response DTO
│   │   ├── controller/
│   │   │   ├── AuthController.java                 # Authentication endpoints
│   │   │   └── HealthController.java               # Health check endpoint
│   │   ├── service/
│   │   │   ├── AuthService.java                    # Authentication logic
│   │   │   └── UserDetailsServiceImpl.java          # User details service
│   │   ├── repository/
│   │   │   └── UserRepository.java                 # User database repository
│   │   ├── security/
│   │   │   ├── JwtTokenProvider.java               # JWT token generation/validation
│   │   │   └── JwtAuthenticationFilter.java        # JWT authentication filter
│   │   └── config/
│   │       └── SecurityConfig.java                 # Spring Security configuration
│   └── resources/
│       └── application.yml                         # Application configuration
└── README.md                                        # This file
```

## Installation & Setup

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Git

### Steps

1. **Navigate to backend directory**
   ```bash
   cd backend-java
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The backend will start on `http://localhost:4000/api`

## Configuration

Edit `src/main/resources/application.yml` for production configuration:

```yaml
app:
  jwt:
    secret: your-long-random-secret-key-at-least-32-characters
    expiration: 86400000  # 24 hours in milliseconds

cors:
  allowed-origins: http://localhost:5173,http://your-frontend-domain.com

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/farmnexus
    username: root
    password: your-password
  jpa:
    hibernate:
      ddl-auto: update
```

## API Endpoints

### Authentication

#### Register User
```http
POST /api/auth/register
Content-Type: application/json

{
  "name": "John Farmer",
  "username": "johnfarmer",
  "password": "securePassword123",
  "role": "FARMER"
}

Response (201 Created):
{
  "id": "u-12345678-...",
  "name": "John Farmer",
  "username": "johnfarmer",
  "role": "FARMER",
  "createdAt": "2026-04-07T10:30:00",
  "token": "eyJhbGciOiJIUzUxMiJ9..."
}
```

#### Login User
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "johnfarmer",
  "password": "securePassword123"
}

Response (200 OK):
{
  "id": "u-12345678-...",
  "name": "John Farmer",
  "username": "johnfarmer",
  "role": "FARMER",
  "createdAt": "2026-04-07T10:30:00",
  "token": "eyJhbGciOiJIUzUxMiJ9..."
}
```

#### Get Current User
```http
GET /api/auth/me
Authorization: Bearer {token}

Response (200 OK):
{
  "message": "Authenticated"
}
```

### Health Check

```http
GET /api/health

Response (200 OK):
{
  "ok": true,
  "service": "farmnexus-backend",
  "time": "2026-04-07T10:30:00"
}
```

## Using JWT Tokens

After login or registration, include the token in all authenticated requests:

```http
Authorization: Bearer {your_jwt_token_here}
```

Example:
```bash
curl -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..." \
     http://localhost:8080/api/auth/me
```

## User Roles

The system supports four roles:

- **ADMIN**: Full system access and user management
- **FARMER**: Access to farming resources and guidance
- **EXPERT**: Can create and manage resources
- **PUBLIC**: Limited public access to resources

## Development

### Creating a New Endpoint

1. Create a controller in `controller/` package
2. Inject required services
3. Add `@GetMapping`, `@PostMapping`, etc. annotations
4. Add role-based security with `@PreAuthorize("hasRole('ADMIN')")`

### Adding a New Entity

1. Create an entity class in `model/` with `@Entity` annotation
2. Create a repository extending `JpaRepository`
3. Create a service for business logic
4. Create a controller for REST endpoints

## Security Features

- **BCrypt Password Hashing**: Industry-standard password encryption
- **JWT Token Validation**: Signature and expiration verification
- **CORS Protection**: Configured for specific origins
- **CSRF Disabled**: Disabled by default (can be enabled for session-based auth)
- **Method-Level Security**: `@PreAuthorize` annotations for fine-grained access control
- **Stateless Sessions**: No server-side session storage (JWT-based)

## Connecting Frontend

Update your frontend API base URL:

```javascript
// React/Vue/etc.
const API_URL = 'http://localhost:8080/api';

const login = async (username, password) => {
  const response = await fetch(`${API_URL}/auth/login`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, password })
  });
  const data = await response.json();
  localStorage.setItem('token', data.token);
  return data;
};

// Include token in requests
const headers = {
  'Authorization': `Bearer ${localStorage.getItem('token')}`,
  'Content-Type': 'application/json'
};
```

## Production Deployment

1. **Update JWT Secret**: Change `app.jwt.secret` to a strong, random value
2. **Configure Database**: Switch to production database (MySQL, PostgreSQL, etc.)
3. **Set Environment Variables**: Use env-specific application files
4. **Enable HTTPS**: Always use HTTPS in production
5. **Update CORS Origins**: Only allow your frontend domain
6. **Set Proper Logging**: Configure log levels appropriately

## Troubleshooting

### 401 Unauthorized
- Ensure token is valid and not expired
- Check `Authorization` header format: `Bearer {token}`
- Verify JWT secret matches between token generation and validation

### 403 Forbidden
- User role doesn't have required permissions
- Check `@PreAuthorize` annotations on endpoints

### Username Already Exists
- Choose a different username
- Usernames are case-insensitive and trimmed

### Database Connection Issues
- Verify H2 is properly configured or switch to production database
- Check database credentials in `application.yml`

## Future Enhancements

- [ ] Resource management endpoints
- [ ] OAuth2/OpenID Connect integration
- [ ] Email verification for registration
- [ ] Password reset functionality
- [ ] User profile management
- [ ] Activity logging and audit trails
- [ ] Rate limiting and throttling

## License

This project is part of FSAD-PS17 Farming Awareness Platform.

## Support

For issues, questions, or contributions, please contact the development team.

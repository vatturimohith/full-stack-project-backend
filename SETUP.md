## Building and Running the Spring Boot Backend

### Quick Start

1. **Install Java 17**
   - Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Backend: `http://localhost:4000/api`
   - Health Check: `http://localhost:8080/api/health`
   - H2 Database Console: `http://localhost:8080/h2-console`

### Default Test Credentials

After startup, the following test users are automatically created:

| Username | Password | Role    |
|----------|----------|---------|
| admin    | admin    | ADMIN   |
| farmer   | farmer   | FARMER  |
| expert   | expert   | EXPERT  |
| public   | public   | PUBLIC  |

### Testing with cURL

**1. Register a new user**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "New Farmer",
    "username": "newfarmer",
    "password": "password123",
    "role": "FARMER"
  }'
```

**2. Login**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "farmer",
    "password": "farmer"
  }'
```

**3. Use the token from login response:**
```bash
curl -X GET http://localhost:8080/api/auth/me \
  -H "Authorization: Bearer {YOUR_TOKEN_HERE}"
```

**4. Check health**
```bash
curl http://localhost:8080/api/health
```

### Connecting Your React Frontend

Update your React app to use this backend:

```javascript
// src/api.js
const API_URL = 'http://localhost:8080/api';

export async function register(name, username, password, role) {
  const response = await fetch(`${API_URL}/auth/register`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name, username, password, role })
  });
  const data = await response.json();
  if (!response.ok) throw new Error(data.error);
  return data;
}

export async function login(username, password) {
  const response = await fetch(`${API_URL}/auth/login`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, password })
  });
  const data = await response.json();
  if (!response.ok) throw new Error(data.error);
  return data;
}

export async function getAuthHeader() {
  const token = localStorage.getItem('token');
  return {
    'Authorization': `Bearer ${token}`,
    'Content-Type': 'application/json'
  };
}
```

### IDE Setup

**Using IntelliJ IDEA:**
1. Open the `backend-java` folder
2. Mark `src/main/java` as Source Root
3. Maven should auto-import dependencies
4. Run `FarmNexusApplication.java` directly

**Using VS Code:**
1. Install "Extension Pack for Java" by Microsoft
2. Open folder → `backend-java`
3. Run in Terminal: `mvn spring-boot:run`

### Switching to Production Database

For PostgreSQL:

1. Add dependency to `pom.xml`:
```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

2. Update `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/farmnexus
    username: postgres
    password: your_password
    driver-class-name: org.postgresql.Driver
  jpa:
    database-platform: org.hibernate.dialect.PostgreSQLDialect
    hibernate:
      ddl-auto: update
```

3. Rebuild: `mvn clean install`


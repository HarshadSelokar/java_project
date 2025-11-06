# College Management & Placement System

A comprehensive College Management System built with Java and Supabase that efficiently manages student placement records, faculty assignments, and classroom details.

## Features

- **User Authentication**: Role-based access control (Admin, Faculty, Student)
- **Student Management**: Complete CRUD operations for student records
- **Faculty Management**: Manage faculty members and their assignments
- **Classroom Allocation**: Assign students and faculty to classrooms
- **Placement Tracking**: Track student placement status and interview details
- **Role-Based Access**:
  - **Admin**: Full CRUD control over all entities
  - **Faculty**: View assigned students and update placement details
  - **Student**: View profile, classroom info, and placement status

## Technology Stack

- **Backend**: Java 17
- **Database**: Supabase (PostgreSQL)
- **REST API**: Jersey (JAX-RS)
- **Server**: Jetty
- **Build Tool**: Maven

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Supabase account and project
- PostgreSQL database access (via Supabase)

## Setup Instructions

### 1. Database Setup

1. Create a Supabase project at [supabase.com](https://supabase.com)
2. Go to your Supabase project dashboard
3. Navigate to SQL Editor
4. Run the SQL schema from `src/main/resources/database_schema.sql` to create all tables

### 2. Environment Configuration

Create a `.env` file in the project root with your Supabase credentials:

```env
SUPABASE_DB_URL=jdbc:postgresql://db.[your-project-ref].supabase.co:5432/postgres
SUPABASE_DB_USER=postgres
SUPABASE_DB_PASSWORD=your-database-password
```

Alternatively, you can set these as environment variables:
- `SUPABASE_DB_URL`
- `SUPABASE_DB_USER`
- `SUPABASE_DB_PASSWORD`

To get your Supabase database URL:
1. Go to your Supabase project settings
2. Navigate to Database settings
3. Copy the connection string (replace `[YOUR-PASSWORD]` with your actual password)

### 3. Build and Run

```bash
# Build the project
mvn clean package

# Run the application
java -jar target/college-management-system-1.0.0.jar
```

Or run directly with Maven:

```bash
mvn clean compile exec:java -Dexec.mainClass="com.college.Main"
```

The server will start on `http://localhost:8080`

## API Endpoints

### Authentication

- `POST /auth/login` - Login user
  ```json
  {
    "email": "user@example.com",
    "password": "password123"
  }
  ```

- `POST /auth/register` - Register new user
  ```json
  {
    "email": "user@example.com",
    "password": "password123",
    "role": "STUDENT"
  }
  ```

### Admin Endpoints

All admin endpoints require authentication headers:
- `X-User-Id`: User UUID from login
- `X-User-Role`: "ADMIN"

**Students:**
- `GET /admin/students` - Get all students
- `GET /admin/students/{id}` - Get student by ID
- `POST /admin/students` - Create student
- `PUT /admin/students/{id}` - Update student
- `DELETE /admin/students/{id}` - Delete student

**Faculties:**
- `GET /admin/faculties` - Get all faculties
- `POST /admin/faculties` - Create faculty
- `PUT /admin/faculties/{id}` - Update faculty
- `DELETE /admin/faculties/{id}` - Delete faculty

**Classrooms:**
- `GET /admin/classrooms` - Get all classrooms
- `POST /admin/classrooms` - Create classroom
- `PUT /admin/classrooms/{id}` - Update classroom
- `DELETE /admin/classrooms/{id}` - Delete classroom

**Placements:**
- `GET /admin/placements` - Get all placements

### Faculty Endpoints

Requires authentication headers with role "FACULTY"

- `GET /faculty/students` - Get assigned students
- `GET /faculty/students/{studentId}/placements` - Get student placements
- `POST /faculty/students/{studentId}/placements` - Create placement record
- `PUT /faculty/placements/{id}` - Update placement record

### Student Endpoints

Requires authentication headers with role "STUDENT"

- `GET /student/profile` - Get student profile
- `GET /student/classroom` - Get classroom information
- `GET /student/placements` - Get placement updates

## Example Usage

### 1. Register an Admin User

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@college.edu",
    "password": "admin123",
    "role": "ADMIN"
  }'
```

### 2. Login

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@college.edu",
    "password": "admin123"
  }'
```

Response:
```json
{
  "userId": "uuid-here",
  "email": "admin@college.edu",
  "role": "ADMIN",
  "message": "Login successful"
}
```

### 3. Create a Student (as Admin)

```bash
curl -X POST http://localhost:8080/admin/students \
  -H "Content-Type: application/json" \
  -H "X-User-Id: [userId-from-login]" \
  -H "X-User-Role: ADMIN" \
  -d '{
    "userId": "[user-uuid]",
    "name": "John Doe",
    "rollNo": "CS2024001",
    "department": "Computer Science",
    "classroomId": "[classroom-uuid]",
    "placementStatus": "NOT_PLACED"
  }'
```

### 4. View Student Profile (as Student)

```bash
curl -X GET http://localhost:8080/student/profile \
  -H "X-User-Id: [student-user-id]" \
  -H "X-User-Role: STUDENT"
```

## Project Structure

```
src/
├── main/
│   ├── java/com/college/
│   │   ├── config/          # Database configuration
│   │   ├── controller/      # REST API controllers
│   │   ├── dao/             # Data Access Objects
│   │   ├── filter/          # Authentication filters
│   │   ├── model/           # Entity models
│   │   ├── service/         # Business logic services
│   │   └── Main.java        # Application entry point
│   └── resources/
│       └── database_schema.sql  # Database schema
```

## Database Schema

The system uses 5 main tables:
- **users**: User authentication and roles
- **students**: Student information and placement status
- **faculties**: Faculty member details
- **classrooms**: Classroom assignments
- **placements**: Placement interview records

## Security Notes

- Currently uses simple password authentication (for development)
- In production, implement proper password hashing (bcrypt, Argon2)
- Use HTTPS for all API calls
- Implement JWT tokens for stateless authentication
- Add rate limiting and input validation

## Future Enhancements

- JWT-based authentication
- Password hashing
- Email notifications
- File uploads for resumes
- Advanced reporting and analytics
- WebSocket for real-time updates

## License

This project is for educational purposes.

## Support

For issues or questions, please refer to the project documentation or contact the development team.


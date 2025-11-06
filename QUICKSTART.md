# Quick Start Guide

## Step 1: Set Up Supabase Database

1. Go to [supabase.com](https://supabase.com) and create a free account
2. Create a new project
3. Wait for the project to be provisioned
4. Go to **SQL Editor** in the left sidebar
5. Copy and paste the contents of `src/main/resources/database_schema.sql`
6. Click **Run** to execute the SQL script

## Step 2: Get Database Credentials

1. In Supabase, go to **Settings** → **Database**
2. Find the **Connection string** section
3. Copy the connection string (it looks like: `postgresql://postgres:[YOUR-PASSWORD]@db.xxxxx.supabase.co:5432/postgres`)
4. Extract the following:
   - **Host**: `db.xxxxx.supabase.co`
   - **Port**: `5432`
   - **Database**: `postgres`
   - **User**: `postgres`
   - **Password**: Your database password

## Step 3: Configure Environment Variables

Create a `.env` file in the project root:

```env
SUPABASE_DB_URL=jdbc:postgresql://db.xxxxx.supabase.co:5432/postgres
SUPABASE_DB_USER=postgres
SUPABASE_DB_PASSWORD=your-password-here
```

**Note**: Replace `xxxxx` with your actual project reference and `your-password-here` with your database password.

## Step 4: Build and Run

```bash
# Install dependencies and build
mvn clean package

# Run the application
java -jar target/college-management-system-1.0.0.jar
```

The server will start on `http://localhost:8080`

## Step 5: Test the API

### Register an Admin User

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"admin@college.edu\",\"password\":\"admin123\",\"role\":\"ADMIN\"}"
```

### Login

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"admin@college.edu\",\"password\":\"admin123\"}"
```

Save the `userId` from the response for subsequent API calls.

### Create a Faculty

First, register a faculty user:

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"faculty@college.edu\",\"password\":\"faculty123\",\"role\":\"FACULTY\"}"
```

Then create the faculty record (replace `[admin-user-id]` and `[faculty-user-id]`):

```bash
curl -X POST http://localhost:8080/admin/faculties \
  -H "Content-Type: application/json" \
  -H "X-User-Id: [admin-user-id]" \
  -H "X-User-Role: ADMIN" \
  -d "{\"userId\":\"[faculty-user-id]\",\"name\":\"Dr. Jane Smith\",\"department\":\"Computer Science\"}"
```

### Create a Classroom

```bash
curl -X POST http://localhost:8080/admin/classrooms \
  -H "Content-Type: application/json" \
  -H "X-User-Id: [admin-user-id]" \
  -H "X-User-Role: ADMIN" \
  -d "{\"name\":\"CS-2024-A\",\"department\":\"Computer Science\",\"year\":2024,\"facultyId\":\"[faculty-id]\"}"
```

### Create a Student

First, register a student user:

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"student@college.edu\",\"password\":\"student123\",\"role\":\"STUDENT\"}"
```

Then create the student record:

```bash
curl -X POST http://localhost:8080/admin/students \
  -H "Content-Type: application/json" \
  -H "X-User-Id: [admin-user-id]" \
  -H "X-User-Role: ADMIN" \
  -d "{\"userId\":\"[student-user-id]\",\"name\":\"John Doe\",\"rollNo\":\"CS2024001\",\"department\":\"Computer Science\",\"classroomId\":\"[classroom-id]\",\"placementStatus\":\"NOT_PLACED\"}"
```

## Troubleshooting

### Database Connection Error

- Verify your `.env` file has correct credentials
- Check that your Supabase project is active
- Ensure the database password is correct (not the account password)
- Make sure your IP is allowed in Supabase (check Database settings)

### Port Already in Use

If port 8080 is already in use, you can change it in `Main.java`:

```java
private static final int PORT = 8081; // Change to any available port
```

### Maven Build Errors

- Ensure Java 17+ is installed: `java -version`
- Ensure Maven is installed: `mvn -version`
- Try cleaning: `mvn clean install`

## Next Steps

- Explore the API endpoints in the README.md
- Implement proper password hashing for production
- Add JWT authentication for better security
- Create a frontend application to interact with the API


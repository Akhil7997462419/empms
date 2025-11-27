# Employee Management System (EMS)

A full-stack Employee Management System built with Spring Boot (Backend) and React (Frontend).

## 🚀 Features

- **Employee Management**: Add, edit, delete, and view employee details
- **Category Management**: Organize employees by categories
- **Authentication**: JWT-based authentication for admin and employees
- **Profile Management**: Employees can view and update their profiles
- **Image Upload**: Support for employee profile images

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Node.js 20+ and npm
- Docker and Docker Compose (for containerized deployment)
- MySQL 8.0 (or use Docker Compose)

## 🛠️ Tech Stack

### Backend
- Spring Boot 3.3.3
- Spring Security with JWT
- Spring Data JPA
- MySQL Database
- Maven

### Frontend
- React 18
- Vite
- Bootstrap 5
- Axios
- React Router

## 📦 Installation & Setup

### Option 1: Using Docker Compose (Recommended)

1. Clone the repository:
```bash
git clone https://github.com/Akhil7997462419/empms.git
cd empms
```

2. Start all services:
```bash
docker-compose up -d
```

3. Access the application:
- Frontend: http://localhost:3002
- Backend API: http://localhost:3000
- MySQL: localhost:3307

### Option 2: Local Development Setup

#### Backend Setup

1. Navigate to backend directory:
```bash
cd backend
```

2. Update `application.properties` with your database configuration:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/backenddb
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. Build and run:
```bash
mvn clean install
mvn spring-boot:run
```

Backend will run on http://localhost:3000

#### Frontend Setup

1. Navigate to frontend directory:
```bash
cd "Front-End Folder"
```

2. Install dependencies:
```bash
npm install
```

3. Update API endpoint in your components (if needed):
   - Default: http://localhost:3000

4. Run development server:
```bash
npm run dev
```

Frontend will run on http://localhost:5173 (Vite default port)

## 🗄️ Database Setup

### Using Docker Compose
The database is automatically set up when you run `docker-compose up`.

### Manual Setup
1. Create a MySQL database:
```sql
CREATE DATABASE ecommerce;
```

2. The application will automatically create tables on first run (using `spring.jpa.hibernate.ddl-auto=update`)

## 🔐 Default Credentials

The application includes a data initializer. Check `backend/src/main/java/com/example/ems/config/DataInitializer.java` for default admin credentials.

## 📁 Project Structure

```
empms/
├── backend/                 # Spring Boot backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/ems/
│   │   │   │       ├── config/      # Configuration classes
│   │   │   │       ├── controller/  # REST controllers
│   │   │   │       ├── model/       # Entity models
│   │   │   │       ├── repository/  # Data repositories
│   │   │   │       ├── security/    # Security configuration
│   │   │   │       └── service/     # Business logic
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── Dockerfile
│   └── pom.xml
├── Front-End Folder/        # React frontend
│   ├── src/
│   │   ├── Components/      # React components
│   │   ├── App.jsx
│   │   └── main.jsx
│   ├── Dockerfile
│   ├── package.json
│   └── vite.config.js
├── docker-compose.yml       # Docker Compose configuration
└── README.md
```

## 🔄 CI/CD Pipeline

This project includes GitHub Actions CI/CD pipeline that:
- Builds and tests the backend
- Builds the frontend
- Builds Docker images
- Validates Docker Compose configuration

The pipeline runs on:
- Push to `main`, `master`, or `develop` branches
- Pull requests to `main`, `master`, or `develop` branches

## 🧪 Testing

### Backend Tests
```bash
cd backend
mvn test
```

### Frontend Tests
```bash
cd "Front-End Folder"
npm test
```

## 🐳 Docker Commands

```bash
# Build and start all services
docker-compose up -d

# View logs
docker-compose logs -f

# Stop all services
docker-compose down

# Rebuild and restart
docker-compose up -d --build

# Stop and remove volumes
docker-compose down -v
```

## 📝 API Endpoints

### Authentication
- `POST /api/auth/login` - Admin/Employee login
- `POST /api/auth/register` - Register new admin

### Employee Management (Admin)
- `GET /api/admin/employees` - Get all employees
- `POST /api/admin/employees` - Create employee
- `PUT /api/admin/employees/{id}` - Update employee
- `DELETE /api/admin/employees/{id}` - Delete employee

### Employee Self-Service
- `GET /api/employee/profile` - Get own profile
- `PUT /api/employee/profile` - Update own profile

### Category Management
- `GET /api/admin/categories` - Get all categories
- `POST /api/admin/categories` - Create category
- `DELETE /api/admin/categories/{id}` - Delete category

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the MIT License.

## 👤 Author

**Akhil**
- GitHub: [@Akhil7997462419](https://github.com/Akhil7997462419)

## 🙏 Acknowledgments

- Original repository: [srikar5960/empms](https://github.com/srikar5960/empms)


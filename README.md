# DSAR Portal - Data Subject Access Request System

An MVP demo of an automated Data Subject Access Request (DSAR) portal where customers submit privacy requests (access, delete, or correct their data), admins process them, and an audit trail logs everything for compliance.

## Tech Stack

- **Backend**: Spring Boot 3.x + Java 17
- **Frontend**: Vue 3 + Vite
- **Authentication**: Spring Security with Basic Auth
- **Data**: In-memory datastore (no database required)

## Project Structure

```
dsar-portal/
├── backend/          (Spring Boot API)
└── frontend/         (Vue 3 SPA)
```

## Running the Application

### Backend Setup

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

### Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

The UI will be available at `http://localhost:5173`

## Demo Credentials

| Role | Username | Password |
|------|----------|----------|
| Customer | customer1 | password |
| Customer | customer2 | password |
| Admin | admin | admin123 |

## Features

### Customer Features
- 📝 Submit new DSAR requests (Access, Delete, Correct)
- 👀 View own requests and their status
- 📊 View request statistics
- 💬 See admin notes on processed requests

### Admin Features
- 📋 View all customer requests
- ✅ Process requests (In Progress, Completed, Rejected)
- 📝 Add notes during processing
- 📜 View complete audit trail of all actions
- 📊 Dashboard with request statistics

## API Endpoints

| Method | Path | Role | Description |
|--------|------|------|-------------|
| POST | /api/requests | CUSTOMER | Submit new DSAR request |
| GET | /api/requests | CUSTOMER | Get own requests |
| GET | /api/requests/all | ADMIN | Get all requests |
| PUT | /api/requests/{id}/status | ADMIN | Update request status |
| GET | /api/audit-logs | ADMIN | Get all audit logs |
| GET | /api/auth/me | ANY | Get current user info |

## Architecture

### Backend Architecture
- **Controllers**: REST endpoints for requests and audit logs
- **Services**: Business logic for processing DSAR requests
- **Repositories**: In-memory data storage with ConcurrentHashMap
- **Models**: DsarRequest, AuditLog
- **Security**: Spring Security with hardcoded users for demo

### Frontend Architecture
- **Views**: LoginView, CustomerDashboard, AdminDashboard
- **Router**: Vue Router with role-based access control
- **Store**: Pinia for authentication state management
- **API**: Axios for HTTP requests with Basic Auth

## Compliance & Audit Trail

Every action is logged to the audit trail including:
- Request creation
- Status updates
- Admin notes
- Timestamp and performer information
- Old and new status values

This ensures full compliance with GDPR and other privacy regulations.

## Notes

- This is an MVP implementation with all data stored in memory
- No database is required for this demo
- Authentication uses hardcoded users for simplicity
- CORS is enabled for localhost development

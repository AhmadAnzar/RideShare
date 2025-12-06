# RideShare Backend API
A RESTful backend for a ride-sharing application (Uber Clone) built with Spring Boot and MongoDB. This project features secure JWT-based authentication, role-based access control (RBAC), and a complete ride lifecycle management system.

## Tech Stack

* **Language:** Java 
* **Framework:** Spring Boot 
* **Database:** MongoDB (Atlas)
* **Security:** Spring Security + JWT (JSON Web Tokens)
* **Build Tool:** Maven

##  Setup & Configuration
This project uses Environment Variables to secure sensitive credentials. You must configure these before running the application locally.

### 1. Clone the Repository
```bash
git clone https://github.com/AhmadAnzar/uber-backend.git
cd uber-backend
```

```bash
Environment Variables to set:

- MONGO_URI  
  Example:  
  mongodb+srv://user:pass@cluster.mongodb.net/uber_clone  

- JWT_SECRET  
  Example:  
  a_long_256bit_secret_key_here  
```

### Run the application
```bash
# Windows
./mvnw.cmd spring-boot:run

# Mac/Linux
./mvnw spring-boot:run
```
The server will start at http://localhost:8080.

## API Endpoints
### Authentication (Public)
```bash
POST	/api/auth/register
```
Register a new user. Role must be ROLE_USER or ROLE_DRIVER.
```bash
POST	/api/auth/login
```
Login with username/password to receive a JWT Bearer Token.

### Passenger Endpoints (Requires ROLE_USER)
```bash
POST /api/v1/rides 
```
Request a new ride from Point A to Point B.

```bash
GET /api/v1/user/rides 
```
View the logged-in user's ride history.

### Driver Endpoints (Requires ROLE_DRIVER)
```bash
GET /api/v1/driver/rides/requests 
```
View all available rides with status REQUESTED.

```bash 
POST /api/v1/driver/rides/{id}/accept
```
Accept a specific ride request.

```bash 
POST /api/v1/rides/{id}/complete
```
Mark an accepted ride as COMPLETED.


## Testing Guide (JSON Payloads)
### 1. Register a User
```bash 
POST /api/auth/register
```
```json
{
  "username": "alice_rider",
  "password": "password123",
  "role": "ROLE_USER"
}
```
### 2. Register a Driver
```bash
POST /api/auth/register
```
```json 
{
  "username": "bob_driver",
  "password": "password123",
  "role": "ROLE_DRIVER"
}
```

### 3. Login (To Get Token)
```bash
POST /api/auth/login
```

```json 
{
    "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```
#### Important: Copy the token and send it in the header for all subsequent requests: Authorization: Bearer <YOUR_TOKEN>

### 4. Create Ride Request
```bash 
POST /api/v1/rides
```
```json{
  "pickupLocation": "A",
  "dropLocation": "B"
}
```

## 📂 Project Structure
```bash
src/main/java/com/ahmad/Uber
├── config/          # Security & JWT Configuration
├── controller/      # REST API Controllers
├── dto/             # Data Transfer Objects (Requests)
├── exception/       # Global Exception Handling
├── model/           # MongoDB Documents (User, Ride)
├── repository/      # Data Access Layer
├── service/         # Business Logic
└── util/            # Helper Classes (JwtUtil)
```


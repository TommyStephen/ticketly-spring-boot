# Ticketly: Event Ticket Booking (Spring Boot + React + MySQL)

A full-stack event ticket booking application built step by step as a learning project.
**Stack:** Spring Boot 3, Spring Data JPA, Spring Security (JWT), MySQL, React (coming soon).

## Features (so far)
- Venue management with reserved-seating and general-admission layouts
- Sections and automatic seat generation
- User registration with BCrypt password hashing
- JWT login with role-based access (CUSTOMER, ORGANISER, ADMIN)
- Validation and consistent JSON error responses

## Prerequisites
- Java 21
- MySQL 8 running locally
- Git

## Run locally
1. Create the database: `CREATE DATABASE ticketing;`
2. Set `DB_PASSWORD` as an environment variable
3. Run `TicketingApplication`

**From the IDE:** run `TicketingApplication`.

**From PowerShell:**
```powershell
$env:DB_PASSWORD = "your_password"
.\mvnw spring-boot:run
```

**As a jar:**
```powershell
.\mvnw clean install -DskipTests
java -jar target\ticketing-0.0.1-SNAPSHOT.jar
```

The API runs at `http://localhost:8080`. A first admin is created at startup:
`admin@ticketly.local` with the password from `ADMIN_PASSWORD`.

## API overview
| Method | URL | Access |
|---|---|---|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |
| GET | /api/auth/me | Logged in |
| GET | /api/venues, /api/venues/{id} | Public |
| POST/PUT/DELETE | /api/venues | Admin |
| GET | /api/venues/{id}/sections | Public |
| POST | /api/venues/{id}/sections | Admin |
| PATCH | /api/admin/users/{id}/role | Admin |

## Learning steps
| Tag | What it covers |
|---|---|
| step-01-venue-crud | Entity, repository, DTO, service, controller, validation |
| step-02-users-registration | Users, roles, BCrypt, admin seeding |
| step-03-jwt-login | JWT login and role-based access control |
| step-04-venue-seating | Venue seating types, sections, seat generation |

**Start from a step:**
```
git switch -c my-practice step-01-venue-crud
```
Replace the tag and the branch name as you like. To see what a step added:
```
git diff step-01-venue-crud step-02-users-registration
```
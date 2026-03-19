# FarmFusion

Full-stack farm product CRUD platform.

## Ì∫Ä Project Overview

- Backend: Spring Boot 3 + Spring Data JPA + MySQL
- Auth: Spring Security + JWT (role-based access control)
- Validation: Jakarta Bean Validation (`@NotBlank`, `@NotNull`, `@Min`)
- Error handling: Global exception handling with `@RestControllerAdvice`
- Frontend: React (minimal starter implementation)
- Deployment: Docker or cloud platform (e.g., Azure/Heroku)

## Ì∑© Features implemented

1. User registration + login with JWT
2. Role-based access: `ROLE_ADMIN`, `ROLE_USER` on endpoints
3. CRUD for `Products`, `Users`, plus paginated product listing
4. Data validation on request payloads
5. Uniform error response on validation/failures
6. Clean REST Paths:
   - `POST /api/auth/register`
   - `POST /api/auth/login`
   - `GET /products`, `GET /products/{id}`, `GET /products/paged`
   - `POST /products`, `PUT /products/{id}`, `DELETE /products/{id}`
   - `GET /api/users`, `GET /api/users/{id}`, etc.

## Ìª†Ô∏è Backend setup

1. Configure `src/main/resources/application.properties`:
   - `spring.datasource.url=jdbc:mysql://localhost:3306/farmfusion_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
   - `spring.datasource.username=root`
   - `spring.datasource.password=<yourpassword>`
   - `app.jwt.secret=<strong-secret>`
   - `app.jwt.expiration-ms=86400000`

2. Build and run

```bash
mvn clean package
mvn spring-boot:run
```

3. Default DB migration via Hibernate `ddl-auto=update`.

## Ì∑™ Testing APIs (sample payloads)

### Register

POST `/api/auth/register`

```json
{ "name": "Admin", "email": "admin@farmfusion.com", "password": "admin123", "role": "ADMIN" }
```

### Login

POST `/api/auth/login`

```json
{ "email": "admin@farmfusion.com", "password": "admin123" }
```

Response:

```json
{ "token": "eyJhbGciOi...", "type": "Bearer" }
```

### Create product (ADMIN or USER)

`POST /products`
Authorization: `Bearer <token>`

```json
{ "name": "Organic Tomato", "description":"Fresh from farm", "price":2.5 }
```

### Paginate products

`GET /products/paged?page=0&size=10`

## Ì≥Å Frontend (React)

Basic React app scaffold done in `frontend/` with API proxy to backend.

- `frontend/package.json` includes dependencies for React.
- `frontend/src/App.js` contains login and product CRUD wire-up.

## Ì≥å Security notes

- Passwords hashed using `BCryptPasswordEncoder`.
- JWT parsed by custom filter `JwtAuthenticationFilter`.
- Role prefix in security `ROLE_` enforced.

## Ì≥ö Deployment

- Build backend as JAR
- Build frontend with `npm run build`, host static or behind reverse proxy.
- Suggested: containerize with Docker, deploy in Kubernetes / cloud app service.

## Ì∂ºÔ∏è Screenshots

Add your own screenshots in `docs/` or embed images and update this README.

## Ì≤° Useful additions

- Add Swagger OpenAPI docs
- Add a file upload for product images
- Add search by category and sorting

---

### Backend tech stack
Spring Boot 3, Spring Data JPA, MySQL, Spring Security, JWT, Jakarta Validation

### Frontend tech stack
React 18, Axios, JWT bearer token storage
"# farmfussion" 

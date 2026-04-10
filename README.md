# E-Notes System

A production-ready notes + todo system with JWT auth, OAuth2 Google login, reminders, file attachments, exports, and a clean React dashboard.

## Folder Structure
- `D:\TimePass\ENotes Backend Application\enotes-backend` - Spring Boot API
- `D:\TimePass\ENotes Backend Application\enotes-frontend` - React UI (Vite + MUI)
- `D:\TimePass\ENotes Backend Application\database\schema.sql` - SQL schema
- `D:\TimePass\ENotes Backend Application\docker-compose.yml` - Local MySQL + backend

## Backend Setup (Java 17 + Spring Boot)
1. Create a MySQL database `enotes_db`.
2. Create the user `enotes_user` with password `password123`.
3. Update `application.yml` if you want different credentials.
4. Build + run:

```bash
mvn clean package
mvn spring-boot:run
```

Swagger UI: `http://localhost:8080/swagger-ui/index.html`
Actuator: `http://localhost:8080/actuator/health`

### Environment Overrides
- `APP_JWT_SECRET` for JWT secret
- `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`

## Frontend Setup (React)
```bash
npm install
npm run dev
```

UI: `http://localhost:3000`

## Docker (MySQL + Backend)
```bash
docker compose up --build
```

## API Summary
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/auth/verify?token=...`
- `POST /api/auth/resend?email=...`
- `GET /api/notes`, `POST /api/notes`, `PUT /api/notes/{id}`, `DELETE /api/notes/{id}`
- `GET /api/notes/search?q=...`
- `GET /api/notes/favorites`
- `POST /api/notes/{id}/favorite`
- `POST /api/notes/{id}/copy`
- `GET /api/notes/{id}/export/pdf`
- `GET /api/notes/{id}/export/excel`
- `GET /api/notes/export/pdf`
- `GET /api/notes/export/excel`
- `GET /api/categories`, `POST /api/categories`, `DELETE /api/categories/{id}`
- `GET /api/todos`, `POST /api/todos`, `PUT /api/todos/{id}`, `DELETE /api/todos/{id}`

## Deployment (AWS)
1. **RDS**: Create MySQL instance, allow security group access from EC2.
2. **EC2**: Install Java 17 and Docker (optional).
3. **Backend**: Build jar, copy to EC2, configure environment variables, run as systemd service or Docker.
4. **Frontend**: Build static assets (`npm run build`) and serve via Nginx or S3 + CloudFront.
5. **Secrets**: Use AWS SSM Parameter Store or Secrets Manager for DB creds and JWT secret.
6. **Monitoring**: Use Actuator + CloudWatch Agent for metrics/logs.

## Notes
- Configure SMTP in `application.yml` to enable email verification + reminders.
- Google OAuth2 requires setting client ID/secret in Spring configuration.

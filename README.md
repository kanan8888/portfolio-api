# Portfolio API

Portfolio API is a Spring Boot backend service for managing user portfolios: projects, experiences, educations, skills, portfolios, and user/auth flows. 

Repository: https://github.com/kanan8888/portfolio-api  
Base API prefix: /api/v1  
Server default port (from application.yml): 5555

Overview
- RESTful API for portfolio-related resources (projects, experiences, educations, skills, portfolios).
- Role-based access control: ADMIN and MEMBER.
- Authentication: JWT access tokens + refresh token in cookie flow.
- Database migrations: Liquibase.
- Pageable endpoints for lists.

Tech stack
- Java 17 🟦
- Spring Boot 🌱
- Spring Data JPA / Hibernate 🧩
- Spring Security 🔒
- Spring Validation ✅
- Liquibase 🧾
- MapStruct 🔁
- Lombok ✨
- JJWT 🔐
- Spring Mail ✉️
- MySQL 🐬
- Gradle ⚙️
- (Optional) springdoc-openapi for Swagger UI 📄

Prerequisites
- JDK 17
- Gradle
- MySQL
- Liquibase changelogs applied during deployment
- Mail credentials if mail features are used

Build & run 
- Using the wrapper:
  ./gradlew build
  ./gradlew bootRun

- Build JAR and run:
  ./gradlew bootJar
  java -jar build/libs/portfolio-api-0.0.1-SNAPSHOT.jar

Configuration
- Server:
  server:
    port: 5555

- JWT (app.jwt):
  app:
    jwt:
      secret-key: "<set-via-env-in-production>"
      access-token-expiration: 900000        # 15 minutes 
      refresh-token-expiration: 604800000   # 7 days 
      refresh-token-path: /api/v1/auth/refresh

- Datasource (MySQL):
  spring:
    datasource:
      url: jdbc:mysql://localhost:9922/PortfolioAPI
      username: user
      password: password
      driver-class-name: com.mysql.cj.jdbc.Driver
    jpa:
      hibernate:
        ddl-auto: none
      show-sql: true
      open-in-view: false

- Liquibase:
  liquibase:
    change-log: db/changelog/db.changelog-master.yaml

- Mail:
  spring:
    mail:
      host: smtp.gmail.com
      port: 587
      username: example@abc.com
      password: <set-via-env-or-secret>
      properties:
        mail:
          smtp:
            auth: true
            starttls:
              enable: true

- Spring Data Web:
  spring:
    data:
      web:
        pageable:
          default-page-size: 5
          max-page-size: 20
        locale: en
        locale-resolver: accept-header

Security recommendations
- Move JWT secret-key, DB password, and mail password to environment variables or a secrets manager.
- Ensure refresh cookie is HttpOnly and Secure in production.
- Consider rotating refresh tokens or storing them server-side for stronger revocation.

Build dependencies
- Lombok
- MapStruct
- mysql-connector-j
- spring-boot-starter-data-jpa
- spring-boot-starter-web
- spring-boot-starter-security
- spring-boot-starter-validation
- liquibase-core
- spring-boot-starter-mail
- jjwt (jjwt-api, jjwt-impl, jjwt-jackson)
- spring-boot-starter-test / JUnit platform

API Endpoints
Notes:
- All endpoints use the /api/v1 prefix.
- Pageable endpoints accept page, size, sort query params.
- Role indicates required authorization (ADMIN / MEMBER) as declared by @PreAuthorize.

1) AuthController (/api/v1/auth)
- POST /api/v1/auth/register
  - Public
  - Body: RegisterRequest
  - Response: RegisterResponse
  - Status: 201 Created

- POST /api/v1/auth/login
  - Public
  - Body: LoginRequest
  - Response: TokenResponse (accessToken, refreshToken)
  - Side-effect: sets refresh token cookie

- POST /api/v1/auth/refresh
  - Public (uses refresh cookie)
  - Response: TokenResponse (new tokens)
  - Side-effect: updates refresh token cookie

- POST /api/v1/auth/logout
  - Public (clears refresh cookie)
  - Response: 200 OK

2) UserController (/api/v1)
- POST /api/v1/users/create-admin — ADMIN
- PUT /api/v1/users/me — ADMIN or MEMBER
- PATCH /api/v1/users/me/change-password — ADMIN or MEMBER
- GET /api/v1/users/check-email?email=... — ADMIN or MEMBER
- GET /api/v1/users/check-username?username=... — ADMIN or MEMBER
- GET /api/v1/users/me — ADMIN or MEMBER
- GET /api/v1/users/{userId} — ADMIN
- GET /api/v1/users/filter — ADMIN (implemented as GET with a request body)
- GET /api/v1/users — ADMIN
- DELETE /api/v1/users/{userId} — ADMIN

3) PortfolioController (/api/v1)
- POST /api/v1/portfolios — MEMBER
- PUT /api/v1/portfolios/{portfolioId} — MEMBER
- GET /api/v1/portfolios/{portfolioId} — ADMIN or MEMBER
- GET /api/v1/users/{userId}/portfolios — ADMIN
- GET /api/v1/users/me/portfolios — MEMBER
- GET /api/v1/portfolios — ADMIN
- DELETE /api/v1/portfolios/{portfolioId} — ADMIN or MEMBER

4) ProjectController (/api/v1)
- POST /api/v1/projects — MEMBER
- PUT /api/v1/projects/{projectId} — MEMBER
- GET /api/v1/projects/{projectId} — ADMIN or MEMBER
- GET /api/v1/portfolios/{portfolioId}/projects — ADMIN or MEMBER
- GET /api/v1/users/{userId}/projects — ADMIN
- GET /api/v1/users/me/projects — MEMBER
- GET /api/v1/projects — ADMIN
- DELETE /api/v1/projects/{projectId} — ADMIN or MEMBER

5) ExperienceController (/api/v1)
- POST /api/v1/experiences — MEMBER
- PUT /api/v1/experiences/{experienceId} — MEMBER
- GET /api/v1/experiences/{experienceId} — ADMIN or MEMBER
- GET /api/v1/portfolios/{portfolioId}/experiences — ADMIN or MEMBER
- GET /api/v1/users/{userId}/experiences — ADMIN
- GET /api/v1/users/me/experiences — MEMBER
- GET /api/v1/experiences — ADMIN
- DELETE /api/v1/experiences/{experienceId} — ADMIN or MEMBER

6) EducationController (/api/v1)
- POST /api/v1/educations — MEMBER
- PUT /api/v1/educations/{educationId} — MEMBER
- GET /api/v1/educations/{educationId} — ADMIN or MEMBER
- GET /api/v1/portfolios/{portfolioId}/educations — ADMIN or MEMBER
- GET /api/v1/users/{userId}/educations — ADMIN
- GET /api/v1/users/me/educations — MEMBER
- GET /api/v1/educations — ADMIN
- DELETE /api/v1/educations/{educationId} — ADMIN or MEMBER

7) SkillController (/api/v1)
- POST /api/v1/skills — MEMBER
- PUT /api/v1/skills/{skillId} — MEMBER
- GET /api/v1/skills/{skillId} — ADMIN or MEMBER
- GET /api/v1/portfolios/{portfolioId}/skills — ADMIN or MEMBER
- GET /api/v1/users/{userId}/skills — ADMIN
- GET /api/v1/users/me/skills — MEMBER
- GET /api/v1/skills — ADMIN
- DELETE /api/v1/skills/{skillId} — ADMIN or MEMBER

Author
Kanan (kanan8888) — https://github.com/kanan8888

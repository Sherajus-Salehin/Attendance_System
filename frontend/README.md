# NJBL Attendance frontend

This is a TypeScript, React, Next.js App Router and Tailwind frontend. Next is configured for static export; Spring Boot serves the exported files from `src/main/resources/static`.

## Local development

1. Start PostgreSQL and set the backend datasource environment variables if your local database values differ.
2. From the backend project root, start Spring Boot with `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).
3. In `frontend/`, run `npm ci` and `npm run dev`.
4. Open `http://localhost:3000`. Development requests to `/api/*` are proxied to Spring Boot at `http://localhost:8080`; the browser still uses relative same-origin API paths.

## Static build and Spring Boot packaging

From `frontend/`:

```sh
npm ci
npm run typecheck
npm run build:spring
```

`build:spring` runs `next build` with `output: "export"`, then copies `frontend/out` into `src/main/resources/static`. Spring Boot serves `/` from `static/index.html`; `StaticFrontendController` forwards `/employees`, `/attendance`, `/leave`, `/manual-attendance`, and `/login` (including trailing slash forms) to their exported `index.html` files for refresh and direct navigation.

Then package from the project root:

```sh
./mvnw test package
java -jar target/attendance-0.0.1-SNAPSHOT.jar
```

Keep generated `frontend/out`, `frontend/node_modules`, and compiled build output out of source control if your repository ignore rules do not already cover them. The Spring `static` directory contains the files packaged into the runnable JAR.

## Deployment with Render and Neon

Create a Neon PostgreSQL database and configure the Render web service with environment variables for `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`. Use the Neon connection string for the URL and keep the password in Render's secret environment settings. The project uses Flyway and Hibernate schema validation; do not disable validation to hide migration problems.

Use a Render build command that builds the static frontend before Maven packages the JAR, for example:

```sh
cd frontend && npm ci && npm run build:spring && cd .. && ./mvnw -DskipTests package
```

Start command:

```sh
java -jar target/attendance-0.0.1-SNAPSHOT.jar
```

The application reads Render's `PORT` environment variable and falls back to 8080 locally. Confirm the Render build logs show `Copied static frontend` and check the deployed root and nested routes. Free service/database tiers can sleep, have limited storage/compute, and may add cold-start delays; check the provider's current limits before a public demo.

## Admin registration and security status

There is currently no login, logout, current-user, password-setting, or registration-authentication endpoint. `BaseUser.pass` exists, but the employee DTO does not accept a password. The employee API currently permits selecting `MANAGER`, while the security filter chain permits all requests. Therefore this frontend deliberately does not pretend to authenticate users, retain a fake session, or claim role-based access control. The sign-in page explains the limitation.

Do not expose this deployment to real employee data or the public as an admin-managed system until the backend adds authentication and authorization. A secure initial-admin flow should:

1. Read an initial admin username and password from protected deployment environment/secrets, never source control.
2. Hash the password with Spring Security's BCrypt `PasswordEncoder` before persistence.
3. Create the initial manager/admin only when no privileged account exists, then disable the bootstrap path.
4. Require authenticated sessions for protected APIs and authorize employee, manager, and monitor actions on the server.
5. Avoid public role selection and self-registration as `MANAGER`; protect admin provisioning with a one-time bootstrap or an already-authorized admin.
6. Rotate/remove bootstrap secrets after first use and provide a controlled password reset path.

Until those backend changes exist, there is no safe first-admin registration procedure and no BCrypt handling in the current application.

## Demo checklist and current limits

- Use fictional employee names, codes, and device IDs. Never use real employee data in a public demo.
- Confirm the backend is connected to the demo database and Flyway has applied V1.
- Add one fictional `MANAGER` employee and a few `USER` employees through the employee screen.
- Record a few logs at different times, generate a daily report, and show the dashboard's present/late values.
- Submit a leave request and a manual attendance request, then demonstrate the pending queue and manager review using the manager employee ID. Approved manual requests create an attendance log.
- Explain that the reviewer ID is currently entered manually because sessions/current-user identity do not exist.

Known functional limits: dashboard attendance is based on generated reports; employee filtering is client-side over the active employee list; request history requires an employee ID; branch values come from the backend enum; no device sync, authentication, authorization, current-user context, or logout API exists. Do not present frontend role labels as a security boundary.

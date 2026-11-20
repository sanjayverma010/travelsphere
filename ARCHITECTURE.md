# TravelSphere — Architecture

## System Overview

```
+-------------------------------------------------------------+
|                        CLIENT LAYER                         |
|   Browser (Vaadin UI / React)   |   Mobile Apps (future)   |
+---------------------+-----------+----------------------------|
                      | HTTPS
+---------------------+---------------------------------------+
|                    API GATEWAY / NGINX                       |
|              (Rate limiting, SSL termination)                |
+---------------------+---------------------------------------+
                      |
+---------------------+---------------------------------------+
|                  SPRING BOOT BACKEND                         |
|  +-----------+  +-------------+  +---------------------+   |
|  | REST API  |  | Security    |  | Vaadin Server-Side  |   |
|  | Contrlrs  |  | JWT Filter  |  | UI Components       |   |
|  +-----+-----+  +-------------+  +---------------------+   |
|  +-----+-----------------------------------------------+   |
|  |                  SERVICE LAYER                       |   |
|  |  AuthService | PlaceService | TripService | etc.    |   |
|  +-----+-----------------------------------------------+   |
|  +-----+-----------------------------------------------+   |
|  |           REPOSITORY LAYER (JPA)                    |   |
|  +-----+-----------------------------------------------+   |
+--------+---------------------------------------------------+
         |
   +-----+-----+
   |           |
+--+--+    +---+---+
|  PG |    | Redis |
| +GIS|    | Cache |
+-----+    +-------+
```

---

## Database Schema

### Entity Relationship Overview

```
users --< user_roles >-- roles
  |
  +--< refresh_tokens
  +--< favourites >-- places
  +--< reviews >-- places
  +--< trips --< trip_stops >-- places

places --< place_images
places >-- place_categories
places (geography POINT 4326)
```

### Tables

| Table | Description |
|---|---|
| `users` | Registered users with hashed passwords |
| `roles` | ROLE_USER, ROLE_ADMIN, ROLE_MODERATOR |
| `user_roles` | Many-to-many join |
| `refresh_tokens` | JWT refresh token store |
| `place_categories` | Hierarchical place categories |
| `places` | Tourism destinations with PostGIS geography |
| `place_images` | Images associated with places |
| `favourites` | User saved places |
| `trips` | User-planned trips |
| `trip_stops` | Ordered stops within a trip |
| `reviews` | User reviews with ratings |
| `admin_audit_logs` | Audit trail for admin actions |

---

## Security Architecture

### Authentication Flow
```
Client -> POST /api/auth/login
       -> Spring Security UsernamePasswordAuthenticationFilter
       -> UserDetailsService.loadUserByUsername()
       -> BCrypt password verification
       -> JWT (access 15min) + Refresh Token (7d) issued
       -> Tokens stored: access in memory, refresh in DB
```

### Authorization
- **JWT filter** validates Bearer token on every request
- **Method security** via `@PreAuthorize` annotations
- **Role hierarchy**: ADMIN > MODERATOR > USER

---

## API Design

- Base path: `/api/v1`
- All responses wrapped in `ApiResponse<T>`
- Paginated responses use `PagedResponse<T>`
- Error codes centralized in `ErrorCode` enum
- OpenAPI 3 docs at `/swagger-ui.html`

---

## Infrastructure

### Docker Services

| Service | Image | Port | Purpose |
|---|---|---|---|
| postgres | postgis/postgis:16-3.4 | 5432 | Primary DB |
| redis | redis:7-alpine | 6379 | Cache + sessions |

### Environment Profiles
- `default` - shared base config
- `dev` - local development (H2 or local PG)
- `prod` - production hardened settings

---

## Tech Decisions

| Decision | Choice | Rationale |
|---|---|---|
| ORM | Spring Data JPA / Hibernate | Standard, well-tested |
| Spatial | PostGIS geography type | True spherical distance queries |
| Auth | Stateless JWT + DB refresh | Scalable, revocable |
| Cache | Redis | Fast, supports TTL |
| Migrations | Flyway | Versioned, repeatable |
| API Docs | SpringDoc OpenAPI 3 | Auto-generated from annotations |
| UI | Vaadin 24 | Server-side, type-safe Java UI |
| Build | Maven + wrapper | Consistent builds without local Maven |

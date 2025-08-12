# Tiffino - Sample Fullstack Project (scaffold)

## Quick start (Docker)

1. Make sure Docker / Docker Compose is installed and running.
2. From this project root run:
   ```
   docker compose up --build
   ```
3. Open:
   - Frontend: http://localhost:3000
   - Backend API: http://localhost:8080/api/foods
   - MySQL (port forwarded to 3307)

Notes:
- Backend is a minimal Spring Boot app and uses MySQL Docker service.
- The project is a scaffold — you'll likely add full JWT auth and other production features.

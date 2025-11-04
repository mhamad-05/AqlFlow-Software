# AqlFlow Software

AqlFlow Software is a combined Spring Boot API and JavaFX desktop client for managing company projects, teams, and supporting resources from a unified workspace.

## Technologies
- **Backend:** Spring Boot, Spring Security, Spring Data JPA, PostgreSQL, OpenPDF, JWT
- **Frontend:** JavaFX, FXML, CSS, Jackson, Java HTTP Client

## Current Capabilities
- Secure authentication with registration, login, and token validation.
- Project CRUD operations with summaries, PDF exports, and advanced filtering.
- JavaFX client featuring dashboards, section navigation, and dynamic project cards.
- Placeholder finance, HR, and settings modules prepared for future workflows.

## Running the Project
1. **Backend:**
   - Navigate to `api/`.
   - Run `./mvnw spring-boot:run` to start the API on port 8081.
2. **Frontend:**
   - Navigate to `frontend/`.
   - Run `./mvnw clean javafx:run` to launch the desktop client.
3. Ensure PostgreSQL is configured according to `api/src/main/resources/application.yml`.

## Maintenance Notes
- The codebase has been cleaned and lightly documented for ease of onboarding and continued development.

# WebFlux Demo

Ett reaktivt Spring Boot-projekt som använder **Spring WebFlux**, **R2DBC**, **PostgreSQL** och **Flyway**.

## Funktioner
- CRUD-endpoints för `Message`-entiteten (`/messages`)
- Reaktiv hantering via `Flux` och `Mono`
- Automatisk databas­migration med Flyway
- JSON-anpassning med `@JsonProperty` och `@JsonIgnore`

## Teknisk miljö
- **Java 17**
- **Spring Boot 3.5.6**
- **PostgreSQL 16**
- **Flyway Migration**
- **R2DBC (Reactive PostgreSQL Driver)**

## Starta applikationen
1. Starta PostgreSQL och skapa databasen `webflux`.
2. Kör projektet i IntelliJ (eller via terminal):
   ```bash
   ./gradlew bootRun

# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this is

AirWatch: a Spring Boot service that will poll hourly air-quality measurements from the German Umweltbundesamt (UBA) API and store them in Postgres. The project is at an early stage: the schema, one seeded station, and a `/hello` endpoint exist; the UBA client, scheduled poller, JPA entities and repositories do not yet.

The repo directory is `liveaqi`, but the Maven artifact, Spring application name, database and Java package (`com.allada.airwatch`) are all `airwatch`. The main class is `LiveAqiApplication`.

## Commands

Requires JDK 25 and Docker. Run everything from the repo root: `application.yml` imports `.env` relative to the working directory.

```bash
cp .env.example .env            # first time only; sets DB_USER / DB_PASSWORD
docker compose up -d            # Postgres 17 on 127.0.0.1:5432, database "airwatch"

./mvnw spring-boot:run          # run the app (Flyway migrates on startup)
./mvnw test                     # all tests
./mvnw test -Dtest=LiveaqiApplicationTests              # one test class
./mvnw test -Dtest=LiveaqiApplicationTests#contextLoads # one test method
./mvnw clean package            # build the jar
```

There is no test-specific datasource (no Testcontainers, no H2). `@SpringBootTest` tests connect to the Docker Compose Postgres, so the container must be running and `.env` must exist or the context fails to load.

No linter or formatter is configured.

## Architecture

**Stack:** Spring Boot 4.2 (Web MVC, Data JPA, Validation, Actuator, Flyway), Lombok, PostgreSQL. Boot 4 uses the modular starter names (`spring-boot-starter-webmvc`, `spring-boot-starter-flyway`, and a matching `-test` starter for each); follow that pattern when adding dependencies.

**Schema is owned by Flyway, not Hibernate.** `spring.jpa.hibernate.ddl-auto` is `validate`, so any entity must match the tables in `src/main/resources/db/migration/` exactly or startup fails. Schema changes go in a new `V<n>__*.sql` migration; do not edit migrations that have already been applied.

**Data model** (`V1`):
- `station` is identified externally by `(source, external_id)`, which is unique. `source` is the data provider (`'UBA'`), `external_id` is that provider's station id. `V2` seeds the only station so far: UBA station `802` (Hamburg Stresemannstraße, code `DEHH026`).
- `measurement` has one row per `(station_id, component, measured_at)`, enforced by a unique constraint, so re-fetching the same hour must upsert or skip rather than insert blindly.
- `component` is restricted by a CHECK constraint to `PM10`, `PM2_5`, `NO2`, `O3`. Supporting another pollutant requires a migration, not just a code change.
- `measured_at` and `fetched_at` are `TIMESTAMPTZ`.

**UBA API:** base URL is configured at `airwatch.uba.base-url` in `application.yml`. UBA returns timestamps in CET, not UTC; convert them before writing `measured_at`.

**Scheduling** is enabled (`@EnableScheduling` on the main class) in preparation for the hourly poller.

**Config:** `open-in-view` is off, so lazy associations must be loaded inside a transaction, not in controllers. Only the `health` actuator endpoint is exposed.

## Notes.md

`Notes.md` is the author's dated problem log (what was tried, what went wrong, what was decided and why). It records, for example, why UBA was chosen over OpenAQ: fresher data and fewer intermediaries between the station and the app.

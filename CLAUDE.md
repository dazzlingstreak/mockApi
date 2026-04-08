# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run

# Run tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=MockApiApplicationTests
```

The server starts on port **9090** (configured in `application.properties`).

## Architecture

This is a Spring Boot 3.5 / Java 21 application that serves deterministic mock REST data — no database, no persistence.

**Request flow:** `HierarchicalMockController` → `HierarchicalMockDataService` → DTOs

### Key design points

- **Data generation** uses [DataFaker](https://github.com/datafaker-net/datafaker) (`net.datafaker:datafaker:2.1.0`) with `Locale.CHINA`. Passing a `seed` makes the response reproducible.
- **`ResponseResult<T>`** mirrors the `zk-middleware` module's `ResponseResult` exactly (same field names, same `buildSuccess`/`buildFail` factory methods, same result codes) so mock responses are drop-in compatible with real API responses.
- **`ResultCode`** uses the same numeric codes as `zk-middleware`: `10000` = success, `10509` = generic failure, `10010` = simulated error.
- **Intentional failure simulation**: requesting `page=4` on `GET /api/mock/hierarchical-items` sleeps for 60 seconds then returns `code=10010`. This is deliberate — used for timeout/error-handling testing in the frontend.
- `size` is capped at 200 server-side regardless of what the caller requests.

### DTO relationships

```
ResponseResult<PageResult<HierarchicalMockItem>>
                              └── List<HierarchicalMockChild>
```

`PageResult` holds `total`, `page`, `size`, `totalPages`, and `records`. `total` counts only top-level items.

### Adding a new mock endpoint

1. Add a controller under `controller/` mapping to `/api/mock/...`.
2. Add a service under `service/` that uses `Faker` to generate data.
3. Add DTOs under `dto/` — plain Java classes (no Lombok on DTOs, Lombok is available but not used on existing DTOs).
4. Return `ResponseResult.buildSuccess(data)` or `ResponseResult.buildFail(ResultCode.XXX)`.

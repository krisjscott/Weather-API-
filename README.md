# WeatherAPI

A Spring Boot weather application that fetches forecast data from the VisualCrossing API, persists it to MySQL, and caches responses using Valkey (Redis-compatible).

## Tech Stack

- **Java 21**
- **Spring Boot 4.1.0** (Web MVC, Data JPA, Cache)
- **Spring Data Redis** (Valkey backend)
- **MySQL** (persistent storage)
- **Valkey** (distributed cache with TTL)
- **VisualCrossing API** (weather data source)
- **Lombok** (boilerplate reduction)

## Prerequisites

- Java 21+
- MySQL server running on `localhost:3306`
- Valkey server running on `localhost:6379`
- VisualCrossing API key ([get one free](https://www.visualcrossing.com/weather-api/))

## Setup

1. Create the MySQL database:
   ```sql
   CREATE DATABASE weather_history;
   ```

2. Set the API key environment variable:
   ```bash
   export VISUALCROSSING_API_KEY=your_api_key_here
   ```

3. Start Valkey:
   ```bash
   valkey-server
   ```

4. Update database credentials in `src/main/resources/application.properties` if needed.

## Running

```bash
set -a && source .env && set +a && ./gradlew bootRun
```

The application starts on `http://localhost:8080`. A frontend test page is available at the same URL.

## API Endpoints

### Weather

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/weather` | Fetch weather for default location (Pune, IND) |
| GET | `/api/weather/city/{city}` | Fetch weather for a specific city |
| GET | `/api/weather/condition/{condition}` | Query stored weather by condition (RAINY, SUNNY, WINDY, HUMID) |

### History

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/history/{city}` | Get all stored weather history for a city |
| DELETE | `/api/history/{city}` | Delete all stored weather history for a city |

## Caching

Caching is handled by Spring Cache with Valkey as the backend:

| Cache Name | TTL | Used By |
|------------|-----|---------|
| `commonWeather` | 15 min | `GET /api/weather` |
| `popularCity` | 30 min | `GET /api/weather/city/{city}` |
| default | 10 min | All other cached operations |

## Project Structure

```
src/main/java/main/weatherApi/
├── WeatherApiApplication.java        # Entry point
├── Config/
│   ├── WeatherConfig.java            # RestClient + API config
│   └── ValkeyConfig.java             # RedisCacheManager with TTL
├── Controller/
│   ├── WeatherController.java        # Weather endpoints
│   └── WeatherHistoryController.java # History endpoints
├── Dto/
│   ├── VisualCrossingResponseDto.java
│   └── WeatherDTO.java
├── Enum/
│   └── Condition.java                # RAINY, SUNNY, WINDY, HUMID
├── Exception/
│   ├── GlobalExceptionHandler.java
│   ├── ApiKeyMissingException.java
│   ├── CityNameEmptyException.java
│   └── ConditionIsEmptyException.java
├── Model/
│   └── Weather.java                  # JPA entity
├── Repository/
│   └── WeatherRepository.java        # Spring Data JPA
└── Service/
    └── WeatherService.java           # Business logic + caching
```

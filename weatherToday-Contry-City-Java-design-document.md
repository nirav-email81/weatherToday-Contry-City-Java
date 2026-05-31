# WeatherToday Country/City Java App - Design Document

## 1. Overview

`weatherToday-Contry-City-Java` is a Java CLI application that lets users select a country and city from a pre-defined list, then fetches current weather and air quality data for the selected city.

The app uses:
- Java 17
- Maven
- Gson for JSON parsing
- `wttr.in` for weather data
- Open-Meteo air quality and geocoding APIs

## 2. Project Structure

- `pom.xml` - Maven configuration, Java 17 compiler settings, dependencies, and packaging.
- `run.bat` - Windows helper script to launch the application.
- `src/main/java/weather/` - main Java source package:
  - `Main.java`
  - `CitySelector.java`
  - `WeatherService.java`
  - `AirQualityService.java`
  - `WeatherData.java`
  - `AirQualityData.java`

## 3. Architecture

The application follows a simple layered design:

1. Presentation / CLI Layer
   - `Main.java`
   - Handles console input, menu navigation, user validation, and output formatting.

2. Domain / Selection Layer
   - `CitySelector.java`
   - Stores countries and cities in-memory using Java records.
   - Provides country and city menus and lookup helpers.

3. Service / API Layer
   - `WeatherService.java`
   - `AirQualityService.java`
   - Handles HTTP requests to external APIs and maps JSON responses to model classes.

4. Data Model Layer
   - `WeatherData.java`
   - `AirQualityData.java`
   - Defines the JSON-mapped domain objects used by the services and presentation layer.

## 4. Data Flow

1. User launches the app.
2. `Main` displays the country list via `CitySelector.displayCountries()`.
3. User selects a country.
4. `Main` displays cities for that country via `CitySelector.displayCities(...)`.
5. User selects a city.
6. `WeatherService.fetchWeather(city)`:
   - Calls `https://wttr.in/{city}?format=j1`
   - Parses the result into `WeatherData`.
7. `AirQualityService.fetchAirQuality(city)`:
   - Uses geocoding API at `https://geocoding-api.open-meteo.com/v1/search` to resolve latitude/longitude.
   - Calls Open-Meteo air quality API at `https://air-quality-api.open-meteo.com/v1/air-quality`.
   - Parses the response into `AirQualityData`.
8. `Main.displayReport(...)` prints the consolidated weather and air quality report.

## 5. Key Components

### 5.1 Main.java

- Entry point and UI controller.
- Loops user input until exit.
- Validates menu choices.
- Delegates data retrieval to services.
- Formats current conditions, daily forecast, hourly forecast, and AQI info.

### 5.2 CitySelector.java

- Defines `City` and `Country` records.
- Builds a static list of countries and cities with over 200 cities.
- Provides indexing, lookup, and display utilities.

### 5.3 WeatherService.java

- Uses Java `HttpClient`.
- Fetches weather in JSON format from `wttr.in`.
- Uses Gson to deserialize into `WeatherData`.
- Handles HTTP status and exceptions gracefully.

### 5.4 AirQualityService.java

- Uses geocoding API to map city names to coordinates.
- Fetches air quality metrics using Open-Meteo’s air quality API.
- Deserializes JSON into `AirQualityData`.
- Returns `null` on failure so the UI can display N/A cleanly.

### 5.5 WeatherData.java

- Contains nested classes for:
  - `CurrentCondition`
  - `DayForecast`
  - `HourlyForecast`
- Converts string API values into typed integers.
- Formats hourly timestamps as human-readable AM/PM.

### 5.6 AirQualityData.java

- Contains `Current` measurements for AQI and pollutant values.
- Provides `aqiCategory(int aqi)` helper to map AQI values to qualitative labels.

## 6. Build and Run

### Build

```bat
mvn clean package
```

### Run

```bat
java -cp "target;lib\gson-2.10.1.jar" weather.Main
```

`run.bat` performs this launch on Windows.

## 7. Dependencies

- `com.google.code.gson:gson:2.10.1`
- Java 17

## 8. Strengths

- Simple CLI interface with a country/city selector.
- Combined weather and air quality data for a richer report.
- Uses standard Java HTTP client and Gson.
- Good separation between UI, services, and model classes.

## 9. Opportunities for improvement

- Move city/country data to a JSON or external data source instead of hard-coded Java records.
- Add caching for API responses to reduce repeated requests.
- Add unit tests for services and data parsing.
- Add error messages for geocoding failures and API rate limiting.
- Support a non-blocking or asynchronous fetch model for better responsiveness.
- Add a README to describe the project, dependencies, and usage.

## 10. Notes

- This workspace is not currently the same Git repository as `https://github.com/nirav-email81/weatherToday-Contry-City-Java`.
- I created this design document locally in `weatherToday-Contry-City-Java-design-document.md`.
- To attach it to the GitHub repo, you can copy it into the repository root, commit, and push it to GitHub.

---

If you want, I can also generate a `README.md` or a proper `DESIGN.md` file formatted for direct inclusion in the repository.

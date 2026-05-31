package weather;

import java.util.Scanner;

import weather.WeatherData.CurrentCondition;
import weather.WeatherData.DayForecast;
import weather.WeatherData.DayForecast.HourlyForecast;

public class Main {
    private static final String SEPARATOR = "=".repeat(50);

    public static void main(String[] args) {
        WeatherService weatherService = new WeatherService();
        AirQualityService aqiService = new AirQualityService();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                CitySelector.displayCountries();
                int countryChoice;
                try {
                    countryChoice = Integer.parseInt(scanner.nextLine().strip());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input.");
                    continue;
                }
                if (countryChoice == 0) {
                    System.out.println("Goodbye!");
                    break;
                }
                if (countryChoice < 1 || countryChoice > CitySelector.getCountryCount()) {
                    System.out.println("Invalid choice.");
                    continue;
                }
                int countryIndex = countryChoice - 1;
                String countryName = CitySelector.getCountryName(countryIndex);

                while (true) {
                    CitySelector.displayCities(countryIndex);
                    int cityChoice;
                    try {
                        cityChoice = Integer.parseInt(scanner.nextLine().strip());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input.");
                        continue;
                    }
                    if (cityChoice == 0) break;
                    if (cityChoice < 1 || cityChoice > CitySelector.getCityCountInCountry(countryIndex)) {
                        System.out.println("Invalid choice.");
                        continue;
                    }
                    String city = CitySelector.getCityName(countryIndex, cityChoice - 1);
                    System.out.println("\nFetching weather for " + city + "...");
                    WeatherData weather = weatherService.fetchWeather(city);
                    if (weather == null) {
                        System.out.println("Could not retrieve weather data.");
                        continue;
                    }
                    System.out.println("Fetching air quality...");
                    AirQualityData aqi = aqiService.fetchAirQuality(city);
                    displayReport(city, countryName, weather, aqi);
                }
            }
        }
    }

    private static void displayReport(String city, String country, WeatherData weather, AirQualityData aqi) {
        System.out.println(SEPARATOR);
        System.out.println("  " + city + ", " + country);
        System.out.println(SEPARATOR);

        CurrentCondition current = weather.getCurrentCondition();
        if (current != null) {
            System.out.println("  Now:  " + current.getDescription()
                + ", " + current.getTempC() + "\u00B0C"
                + " (feels like " + current.getFeelsLikeC() + "\u00B0C)");
            System.out.println("  Wind: " + current.getWindSpeedKmph() + " km/h"
                + ", Humidity: " + current.getHumidity() + "%");
        }

        DayForecast today = weather.getTodayForecast();
        if (today != null) {
            System.out.println("  Hi/Lo: " + today.getMaxTempC() + "\u00B0C / "
                + today.getMinTempC() + "\u00B0C");
            System.out.println(SEPARATOR);
            System.out.println("  Hourly Forecast (" + today.getDate() + "):");
            System.out.println("  " + "-".repeat(48));
            System.out.printf("  %-8s %-22s %-6s %-6s%n", "Time", "Condition", "Temp", "Humidity");
            System.out.println("  " + "-".repeat(48));
            for (HourlyForecast h : today.getHourly()) {
                System.out.printf("  %-8s %-22s %-6s %-6s%n",
                    h.getTimeFormatted(),
                    h.getDescription(),
                    h.getTempC() + "\u00B0C",
                    h.getHumidity() + "%");
            }
        }

        if (aqi != null && aqi.getCurrent() != null) {
            var c = aqi.getCurrent();
            int aqiVal = c.getUsAqi();
            System.out.println(SEPARATOR);
            System.out.println("  Air Quality Index: " + aqiVal + " (" + AirQualityData.aqiCategory(aqiVal) + ")");
            System.out.printf("  PM2.5: %.1f \u00B5g/m\u00B3  PM10: %.1f \u00B5g/m\u00B3%n", c.getPm25(), c.getPm10());
            System.out.printf("  O\u2083: %.1f \u00B5g/m\u00B3  NO\u2082: %.1f \u00B5g/m\u00B3%n", c.getOzone(), c.getNitrogenDioxide());
            System.out.printf("  CO: %.0f \u00B5g/m\u00B3  SO\u2082: %.1f \u00B5g/m\u00B3%n", c.getCarbonMonoxide(), c.getSulphurDioxide());
        } else {
            System.out.println(SEPARATOR);
            System.out.println("  Air Quality: N/A");
        }
        System.out.println(SEPARATOR);
    }
}

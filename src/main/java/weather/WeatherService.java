package weather;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import com.google.gson.Gson;

public class WeatherService {
    private static final String BASE_URL = "https://wttr.in/";
    private final HttpClient client;
    private final Gson gson;

    public WeatherService() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public WeatherData fetchWeather(String city) {
        try {
            String encoded = URLEncoder.encode(city, StandardCharsets.UTF_8);
            String url = BASE_URL + encoded + "?format=j1";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                System.out.println("API error: HTTP " + response.statusCode());
                return null;
            }
            return gson.fromJson(response.body(), WeatherData.class);
        } catch (Exception e) {
            System.out.println("Error fetching weather: " + e.getMessage());
            return null;
        }
    }
}

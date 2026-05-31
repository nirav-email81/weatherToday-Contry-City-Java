package weather;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class AirQualityService {
    private static final String GEO_URL = "https://geocoding-api.open-meteo.com/v1/search?count=1&language=en&format=json&name=";
    private static final String AQI_URL = "https://air-quality-api.open-meteo.com/v1/air-quality?current=us_aqi,pm2_5,pm10,ozone,nitrogen_dioxide,carbon_monoxide,sulphur_dioxide&latitude=";
    private final HttpClient client;
    private final Gson gson;

    public AirQualityService() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public AirQualityData fetchAirQuality(String city) {
        try {
            double[] coords = geocode(city);
            if (coords == null) return null;
            return fetchAqi(coords[0], coords[1]);
        } catch (Exception e) {
            return null;
        }
    }

    private double[] geocode(String city) {
        try {
            String encoded = URLEncoder.encode(city, StandardCharsets.UTF_8);
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(GEO_URL + encoded))
                    .GET()
                    .build();
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200) return null;

            JsonObject obj = JsonParser.parseString(res.body()).getAsJsonObject();
            if (!obj.has("results")) return null;

            var result = obj.getAsJsonArray("results").get(0).getAsJsonObject();
            double lat = result.get("latitude").getAsDouble();
            double lon = result.get("longitude").getAsDouble();
            return new double[]{lat, lon};
        } catch (Exception e) {
            return null;
        }
    }

    private AirQualityData fetchAqi(double lat, double lon) {
        try {
            String url = AQI_URL + lat + "&longitude=" + lon;
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200) return null;
            return gson.fromJson(res.body(), AirQualityData.class);
        } catch (Exception e) {
            return null;
        }
    }
}

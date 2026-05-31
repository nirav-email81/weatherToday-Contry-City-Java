package weather;

import java.util.List;

import com.google.gson.annotations.SerializedName;

public class WeatherData {
    private List<CurrentCondition> current_condition;
    private List<DayForecast> weather;

    public static class CurrentCondition {
        @SerializedName("FeelsLikeC")
        private String feelsLikeC;
        private String humidity;
        @SerializedName("temp_C")
        private String tempC;
        @SerializedName("windspeedKmph")
        private String windSpeedKmph;
        private List<WeatherDesc> weatherDesc;

        private static class WeatherDesc {
            private String value;
        }

        public int getTempC() {
            return Integer.parseInt(tempC);
        }

        public int getHumidity() {
            return Integer.parseInt(humidity);
        }

        public int getWindSpeedKmph() {
            return Integer.parseInt(windSpeedKmph);
        }

        public int getFeelsLikeC() {
            return Integer.parseInt(feelsLikeC);
        }

        public String getDescription() {
            if (weatherDesc != null && !weatherDesc.isEmpty()) {
                return weatherDesc.get(0).value.strip();
            }
            return "N/A";
        }
    }

    public static class DayForecast {
        private String date;
        @SerializedName("maxtempC")
        private String maxTempC;
        @SerializedName("mintempC")
        private String minTempC;
        private List<HourlyForecast> hourly;

        public String getDate() { return date; }
        public int getMaxTempC() { return Integer.parseInt(maxTempC); }
        public int getMinTempC() { return Integer.parseInt(minTempC); }
        public List<HourlyForecast> getHourly() { return hourly; }

        public static class HourlyForecast {
            @SerializedName("FeelsLikeC")
            private String feelsLikeC;
            private String humidity;
            @SerializedName("tempC")
            private String tempC;
            private String time;
            @SerializedName("windspeedKmph")
            private String windSpeedKmph;
            private List<WeatherDesc> weatherDesc;

            private static class WeatherDesc {
                private String value;
            }

            public int getTempC() { return Integer.parseInt(tempC); }
            public int getWindSpeedKmph() { return Integer.parseInt(windSpeedKmph); }
            public int getHumidity() { return Integer.parseInt(humidity); }
            public int getFeelsLikeC() { return Integer.parseInt(feelsLikeC); }
            public String getDescription() {
                if (weatherDesc != null && !weatherDesc.isEmpty()) {
                    return weatherDesc.get(0).value.strip();
                }
                return "N/A";
            }
            public String getTimeFormatted() {
                if (time == null) return "N/A";
                int t = Integer.parseInt(time);
                int h = t / 100;
                if (h == 0) return "12 AM";
                if (h < 12) return h + " AM";
                if (h == 12) return "12 PM";
                return (h - 12) + " PM";
            }
        }
    }

    public CurrentCondition getCurrentCondition() {
        if (current_condition != null && !current_condition.isEmpty()) {
            return current_condition.get(0);
        }
        return null;
    }

    public DayForecast getTodayForecast() {
        if (weather != null && !weather.isEmpty()) {
            return weather.get(0);
        }
        return null;
    }
}

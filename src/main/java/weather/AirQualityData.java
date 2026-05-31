package weather;

import com.google.gson.annotations.SerializedName;

public class AirQualityData {
    private Current current;

    public static class Current {
        @SerializedName("us_aqi")
        private int usAqi;
        @SerializedName("pm2_5")
        private double pm25;
        @SerializedName("pm10")
        private double pm10;
        private double ozone;
        @SerializedName("nitrogen_dioxide")
        private double nitrogenDioxide;
        @SerializedName("carbon_monoxide")
        private double carbonMonoxide;
        @SerializedName("sulphur_dioxide")
        private double sulphurDioxide;

        public int getUsAqi() { return usAqi; }
        public double getPm25() { return pm25; }
        public double getPm10() { return pm10; }
        public double getOzone() { return ozone; }
        public double getNitrogenDioxide() { return nitrogenDioxide; }
        public double getCarbonMonoxide() { return carbonMonoxide; }
        public double getSulphurDioxide() { return sulphurDioxide; }
    }

    public Current getCurrent() { return current; }

    public static String aqiCategory(int aqi) {
        if (aqi <= 50) return "Good";
        if (aqi <= 100) return "Moderate";
        if (aqi <= 150) return "Unhealthy for Sensitive Groups";
        if (aqi <= 200) return "Unhealthy";
        if (aqi <= 300) return "Very Unhealthy";
        return "Hazardous";
    }
}

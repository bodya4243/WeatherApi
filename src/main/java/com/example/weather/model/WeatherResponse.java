package com.example.weather.model;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

import java.util.List;

@Data
public class WeatherResponse {

    @SerializedName("location")
    private Location location;

    @SerializedName("forecast")
    private Forecast forecast;

    @Data
    public static class Location {

        @SerializedName("name")
        private String city;
        private String country;
    }

    @Data
    public static class Forecast {

        @SerializedName("forecastday")
        private List<ForecastDay> forecastDays;
    }

    @Data
    public static class ForecastDay {

        @SerializedName("date")
        private String time;
        private Day day;

        @SerializedName("hour")
        private List<Hour> hours;
    }

    @Data
    public static class Day {

        @SerializedName("maxtemp_c")
        private Double maxTemp;

        @SerializedName("mintemp_c")
        private Double minTemp;

        @SerializedName("maxwind_kph")
        private Double maxWind;

        @SerializedName("avghumidity")
        private Integer humidity;
    }

    @Data
    public static class Hour {
        private String time;

        @SerializedName("wind_dir")
        private String windDir;
    }
}

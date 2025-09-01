package com.example.weather.io;

import com.example.weather.model.WeatherResponse;
import com.example.weather.service.WeatherService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Component
public class ForecastWriter {
    private final WeatherService weatherService;

    private static final String TOMORROW_DATE = String.valueOf(LocalDate.now().plusDays(1));

    public String writeForecast() {
        StringBuilder builder = new StringBuilder();
        WeatherResponse currentForecast;
        List<String> cities = List.of("Chisinau", "Madrid", "Kyiv", "Amsterdam");

        builder.append(String.format("%-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s%n",
                "City", "Date", "Min Temp C", "Max Temp C", "Humidity %", "Wind kph", "Wind Dir"));
        builder.append("-".repeat(90)).append("\n");

        for (String city : cities) {
            currentForecast = weatherService.getForecast(city, TOMORROW_DATE);
            WeatherResponse.ForecastDay tomorrow = currentForecast.getForecast().getForecastDays().getFirst();

            String windDir = tomorrow.getHours() != null && !tomorrow.getHours().isEmpty()
                    ? tomorrow.getHours().getFirst().getWindDir()
                    : "-";

            builder.append(String.format("%-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s%n",
                    currentForecast.getLocation().getCity(),
                    tomorrow.getTime(),
                    tomorrow.getDay().getMinTemp(),
                    tomorrow.getDay().getMaxTemp(),
                    tomorrow.getDay().getHumidity(),
                    tomorrow.getDay().getMaxWind(),
                    windDir
            ));
        }

        return builder.toString();
    }

}

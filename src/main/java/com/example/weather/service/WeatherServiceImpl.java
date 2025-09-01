package com.example.weather.service;

import com.example.weather.configuration.WeatherApi;
import com.example.weather.model.WeatherResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;

@RequiredArgsConstructor
@Service
public class WeatherServiceImpl implements WeatherService {

    @Value("${weather.api.key}")
    private String weatherApiKey;

    private final WeatherApi weatherApi;

    @Override
    public WeatherResponse getForecast(String location, String forecastDate) {
        try {
            return weatherApi.getForecast(weatherApiKey ,location, forecastDate).execute().body();
        } catch (IOException e) {
            throw new RuntimeException("Error fetching forecast", e);
        }
    }
}

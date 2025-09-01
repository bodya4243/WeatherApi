package com.example.weather;

import com.example.weather.io.ForecastWriter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WeatherApplication {

	public static void main(String[] args) {
		var app = SpringApplication.run(WeatherApplication.class, args);

		ForecastWriter forecastWriter = app.getBean(ForecastWriter.class);
		System.out.println(forecastWriter.writeForecast());
		System.exit(0);
	}
}

package org.MySpring.Services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WeatherService {

    private final RestTemplate RT = new RestTemplate();

    public Map<String, Object> getCurrentWeather(double latitude, double longitude) {
        // Add lon & lat like query params

        String url = String.format(
                "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s&current=temperature_2m,wind_speed_10m",
                latitude, longitude
        );

        return RT.getForObject(url, Map.class);
    }
}

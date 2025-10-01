package org.MySpring.Controllers;

import org.MySpring.Services.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class WeatherController {

    @Autowired
    private WeatherService WS;


    @GetMapping("/weather/current")
    public Map<String, Object> getCurrentWeather(
            @RequestParam double lat,
            @RequestParam double lon
    ) {
        return WS.getCurrentWeather(lat, lon);
    }
}

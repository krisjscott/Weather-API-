package main.weatherApi.Controller;

import lombok.RequiredArgsConstructor;
import main.weatherApi.Enum.Condition;
import main.weatherApi.Model.Weather;
import main.weatherApi.Service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping
    public ResponseEntity<List<Weather>> findAll() {
        return ResponseEntity.ok(weatherService.findAll());
    }

    @GetMapping("/city/{city}")
    public List<Weather> findByCity(@PathVariable String city) {
        return weatherService.cityWeather(city);
    }

    @GetMapping("/condition/{condition}")
    public List<Weather> findByCondition(@PathVariable Condition condition) {
        return weatherService.findByCondition(condition);
    }
}

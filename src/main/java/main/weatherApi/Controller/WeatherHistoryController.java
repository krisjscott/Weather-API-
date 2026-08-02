package main.weatherApi.Controller;

import lombok.RequiredArgsConstructor;
import main.weatherApi.Model.Weather;
import main.weatherApi.Service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class WeatherHistoryController {

    private final WeatherService weatherService;

    @GetMapping("/{city}")
    public ResponseEntity<List<Weather>> getHistory(@PathVariable String city){
        return ResponseEntity.ok(weatherService.getHistory(city));
    }

    @DeleteMapping("/{city}")
    public ResponseEntity<Void> deleteHistory(@PathVariable String city){
        weatherService.clearCity(city);
        return ResponseEntity.noContent().build();
    }

}

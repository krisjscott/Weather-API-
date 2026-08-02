package main.weatherApi.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import main.weatherApi.Config.WeatherConfig;
import main.weatherApi.Dto.VisualCrossingResponseDto;
import main.weatherApi.Dto.WeatherDTO;
import main.weatherApi.Enum.Condition;
import main.weatherApi.Exception.CityNameEmptyException;
import main.weatherApi.Exception.ConditionIsEmptyException;
import main.weatherApi.Model.Weather;
import main.weatherApi.Repository.WeatherRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherService {
    private final WeatherRepository weatherRepository;
    private final RestClient weatherRestClient;
    private final WeatherConfig weatherConfig;

    @Cacheable(value = "commonWeather")
    public List<Weather> findAll() {
        VisualCrossingResponseDto response = weatherRestClient.get()
                .uri("/{location}?key={apiKey}", weatherConfig.getDefaultLocation(), weatherConfig.getApiKey())
                .retrieve()
                .body(VisualCrossingResponseDto.class);

        if (response == null || response.getDays() == null || response.getDays().isEmpty()) {
            throw new CityNameEmptyException("No weather records retrieved from external API");
        }

        List<Weather> weatherList = mapToWeatherList(response);
        return weatherRepository.saveAll(weatherList);
    }

    @Cacheable(value = "popularCity", key = "#city")
    public List<Weather> cityWeather(String city) {
        if (city.isEmpty()) {
            throw new CityNameEmptyException("No city mentioned");
        }

        VisualCrossingResponseDto response = weatherRestClient.get()
                .uri("/{location}?key={apiKey}", city, weatherConfig.getApiKey())
                .retrieve()
                .body(VisualCrossingResponseDto.class);

        if (response != null && response.getDays() != null && !response.getDays().isEmpty()) {
            List<Weather> weatherList = mapToWeatherList(response);
            weatherRepository.saveAll(weatherList);
        }

        return weatherRepository.findByLocation(city);
    }

    @Transactional
    public void clearCity(String city) {
        weatherRepository.deleteByLocation(city);
    }
    public List<Weather> getHistory(String city) {
         return weatherRepository.findByLocation(city);
    }
    public List<Weather> findByCondition(Condition condition) {
        return weatherRepository.findByWeatherCondition(condition);
    }

    private List<Weather> mapToWeatherList(VisualCrossingResponseDto response) {
        List<Weather> weatherList = new ArrayList<>();
        String location = response.getResolvedAddress() != null ? response.getResolvedAddress() : response.getAddress();

        for (VisualCrossingResponseDto.DayData day : response.getDays()) {
            Weather weather = new Weather();
            weather.setLocation(location);
            weather.setWeatherDate(LocalDate.parse(day.getDatetime()));
            weather.setTemperature(day.getTemp());
            weather.setHumidity(day.getHumidity());
            weather.setWeatherCondition(mapCondition(day.getConditions()));
            weather.setFetchedAt(LocalDateTime.now());
            weatherList.add(weather);
        }
        return weatherList;
    }

    private Condition mapCondition(String conditions) {
        if (conditions == null){
            throw new ConditionIsEmptyException("No condition found");
        }
        String lower = conditions.toLowerCase();
        if (lower.contains("rain") || lower.contains("snow")) return Condition.RAINY;
        if (lower.contains("wind")) return Condition.WINDY;
        if (lower.contains("humid") || lower.contains("fog")) return Condition.HUMID;
        return Condition.SUNNY;
    }
}

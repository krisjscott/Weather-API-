package main.weatherApi.Repository;

import jakarta.transaction.Transactional;
import main.weatherApi.Enum.Condition;
import main.weatherApi.Model.Weather;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WeatherRepository extends JpaRepository<Weather,Long> {
    List<Weather> findByLocation(String location);
    List<Weather> findByWeatherCondition(Condition weatherCondition);


    void deleteByLocation(String location);
}

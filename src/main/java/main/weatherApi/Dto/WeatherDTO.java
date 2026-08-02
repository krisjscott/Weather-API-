package main.weatherApi.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import main.weatherApi.Enum.Condition;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WeatherDTO {
    private String Location;
    private Condition weatherCondition;
    private Double temperature;
    private Double humidity;
    private LocalDateTime fetchedAt;
}

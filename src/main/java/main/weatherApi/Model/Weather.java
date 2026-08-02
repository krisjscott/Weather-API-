package main.weatherApi.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import main.weatherApi.Enum.Condition;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "weather_history")
public class Weather implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;

    @Column(name = "weather_date")
    private LocalDate weatherDate;
    private Double temperature;
    private Double humidity;

    @Column(name = "weather_condition")
    private Condition weatherCondition;

    @Column(name = "fetched_at")
    private LocalDateTime fetchedAt;


}

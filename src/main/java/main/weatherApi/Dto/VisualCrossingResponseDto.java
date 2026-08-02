package main.weatherApi.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class VisualCrossingResponseDto {
    private String resolvedAddress;
    private String address;
    private Double latitude;
    private Double longitude;
    private String timezone;
    private List<DayData> days;
    private CurrentConditions currentConditions;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class DayData {
        private String datetime;
        private Double tempmax;
        private Double tempmin;
        private Double temp;
        private Double humidity;
        private Double precip;
        private Double windspeed;
        private Double pressure;
        private Double cloudcover;
        private String conditions;
        private String icon;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class CurrentConditions {
        private String datetime;
        private Double temp;
        private Double humidity;
        private Double windspeed;
        private Double pressure;
        private Double cloudcover;
        private String conditions;
        private String icon;
    }
}

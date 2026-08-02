package main.weatherApi.Config;

import lombok.Getter;
import main.weatherApi.Exception.ApiKeyMissingException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.util.Objects;

@Configuration
public class WeatherConfig {

    @Value("${visualcrossing.api.base-url}")
    private String baseUrl;

    @Value("${visualcrossing.api.key}")
    private String apiKey;

    @Getter
    @Value("${visualcrossing.api.default-location}")
    private String defaultLocation;

    @Bean
    public RestClient weatherRestClient() {
        return RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public String getApiKey() {
        if (Objects.equals(apiKey, "")||apiKey == null||apiKey.isBlank()) {
            throw new ApiKeyMissingException("NO ENV FOUND");
        }
        return apiKey;
    }

}

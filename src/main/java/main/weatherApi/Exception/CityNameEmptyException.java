package main.weatherApi.Exception;

public class CityNameEmptyException extends RuntimeException {
    public CityNameEmptyException(String message) {
        super(message);
    }
}

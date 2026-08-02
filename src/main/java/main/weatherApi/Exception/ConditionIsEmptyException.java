package main.weatherApi.Exception;

public class ConditionIsEmptyException extends RuntimeException {
    public ConditionIsEmptyException(String message) {
        super(message);
    }
}

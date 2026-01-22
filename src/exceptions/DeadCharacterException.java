package exceptions;

public class DeadCharacterException extends RuntimeException {
    public DeadCharacterException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "МЕРТВЫЙ ПЕРСОНАЖ: " + super.getMessage();
    }
}
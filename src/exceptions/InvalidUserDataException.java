package exceptions;

public class InvalidUserDataException extends RegistrationException {
    public InvalidUserDataException(String message) {
        super(message);
    }
}
package fastfood.exception;

public class InvalidOrderIdException extends RuntimeException{
    public InvalidOrderIdException(String message) {
        super(message);
    }
}

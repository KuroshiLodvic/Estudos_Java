package lab06.exception;

public class NotaInvalidaException extends RuntimeException {
    public NotaInvalidaException() {
        super("A nota é inválida!");
    }
}

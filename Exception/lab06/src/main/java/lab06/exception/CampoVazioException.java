package lab06.exception;

public class CampoVazioException extends RuntimeException {
    public CampoVazioException() {
        super("Nenhum valor foi fornecido, campo vazio!");
    }
}

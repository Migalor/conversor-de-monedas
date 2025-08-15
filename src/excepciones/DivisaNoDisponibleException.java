package excepciones;

public class DivisaNoDisponibleException extends RuntimeException {
    public DivisaNoDisponibleException(String message) {
        super(message);
    }
}

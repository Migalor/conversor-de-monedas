package excepciones;

public class ApiKeyNoDisponible extends RuntimeException {
    public ApiKeyNoDisponible(String message) {
        super(message);
    }
}

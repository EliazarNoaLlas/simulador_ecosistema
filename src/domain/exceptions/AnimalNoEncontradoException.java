package domain.exceptions;

public class AnimalNoEncontradoException extends RuntimeException {
    public AnimalNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
package excepciones;

// Identifica cambios de estado que no están permitidos.
public class CambioEstadoNoPermitidoException extends RuntimeException {

    public CambioEstadoNoPermitidoException(String mensaje) {
        super(mensaje);
    }

    public CambioEstadoNoPermitidoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

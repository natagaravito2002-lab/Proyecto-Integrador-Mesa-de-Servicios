package excepciones;

// Identifica errores al asignar una solicitud.
public class AsignacionNoPermitidaException extends RuntimeException {

    public AsignacionNoPermitidaException(String mensaje) {
        super(mensaje);
    }

    public AsignacionNoPermitidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

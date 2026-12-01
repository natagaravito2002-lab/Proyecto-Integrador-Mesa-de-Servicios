
package dominio;

import excepciones.SolicitudInvalidaException;

// Representa una solicitud de un servicio o recurso.
public class SolicitudRequerimiento extends Solicitud {

    private final String servicioSolicitado;

    // Guarda el servicio que necesita el usuario.
    public SolicitudRequerimiento(String codigo, String titulo,
                                  String descripcion, Solicitante solicitante,
                                  Prioridad prioridad, String servicioSolicitado) {

        super(codigo, titulo, descripcion, solicitante, prioridad);

        if (servicioSolicitado == null || servicioSolicitado.isBlank()) {
            throw new SolicitudInvalidaException(
                "El servicio solicitado es obligatorio"
            );
        }

        this.servicioSolicitado = servicioSolicitado;
    }

    public String getServicioSolicitado() {
        return servicioSolicitado;
    }

    // Devuelve la categoría de la solicitud.
    @Override
    public String obtenerCategoria() {
        return "Requerimiento";
    }
}


package dominio;

import excepciones.SolicitudInvalidaException;

// Representa una solicitud por una falla o problema.
public class SolicitudIncidente extends Solicitud {

    private final String equipoAfectado;

    // Guarda el equipo que presenta el problema.
    public SolicitudIncidente(String codigo, String titulo,
                              String descripcion, Solicitante solicitante,
                              Prioridad prioridad, String equipoAfectado) {

        super(codigo, titulo, descripcion, solicitante, prioridad);

        if (equipoAfectado == null || equipoAfectado.isBlank()) {
            throw new SolicitudInvalidaException(
                "El equipo afectado es obligatorio"
            );
        }

        this.equipoAfectado = equipoAfectado;
    }

    public String getEquipoAfectado() {
        return equipoAfectado;
    }

    // Devuelve la categoría de la solicitud.
    @Override
    public String obtenerCategoria() {
        return "Incidente";
    }
}


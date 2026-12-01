package dominio;

import java.time.LocalDateTime;

// Guarda los cambios realizados en una solicitud.
public class HistorialCambio {

    private final LocalDateTime fecha;
    private final String descripcion;
    private final String responsable;

    // Registra la fecha, el cambio y quién lo realizó.
    public HistorialCambio(String descripcion, String responsable) {

        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción es obligatoria");
        }

        if (responsable == null || responsable.isBlank()) {
            throw new IllegalArgumentException("El responsable es obligatorio");
        }

        this.fecha = LocalDateTime.now();
        this.descripcion = descripcion;
        this.responsable = responsable;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getResponsable() {
        return responsable;
    }
}

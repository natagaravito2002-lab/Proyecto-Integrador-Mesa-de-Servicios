
package dominio;

// Representa a quien registra las solicitudes.
public class Solicitante extends Usuario {

    private final String area;

    // Guarda los datos del solicitante.
    public Solicitante(String id, String nombre, String correo, String area) {
        super(id, nombre, correo);

        if (area == null || area.isBlank()) {
            throw new IllegalArgumentException("El área es obligatoria");
        }

        this.area = area;
    }

    public String getArea() {
        return area;
    }

    // Devuelve el rol del usuario.
    @Override
    public String obtenerRol() {
        return "Solicitante";
    }
}

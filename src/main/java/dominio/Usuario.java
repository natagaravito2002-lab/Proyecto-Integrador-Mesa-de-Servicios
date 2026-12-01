package dominio;

// Guarda los datos comunes de los usuarios.
public abstract class Usuario {

    private final String id;
    private final String nombre;
    private final String correo;
    private boolean activo;

    // Valida y guarda la información del usuario.
    public Usuario(String id, String nombre, String correo) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID es obligatorio");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (correo == null || correo.isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }

        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.activo = true;
    }

    // Permiten consultar los datos del usuario.
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean isActivo() {
        return activo;
    }

    // Permite activar o desactivar un usuario.
    public void cambiarEstado(boolean activo) {
        this.activo = activo;
    }

    // Cada usuario define su propio rol.
    public abstract String obtenerRol();
}

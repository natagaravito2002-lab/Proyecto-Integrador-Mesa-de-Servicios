package dominio;

// Representa a quien supervisa el servicio.
public class Coordinador extends Usuario {

    // Guarda los datos del coordinador.
    public Coordinador(String id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    // Devuelve el rol del usuario.
    @Override
    public String obtenerRol() {
        return "Coordinador";
    }
}


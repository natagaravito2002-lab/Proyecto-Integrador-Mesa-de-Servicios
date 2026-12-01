
package dominio;

import excepciones.AsignacionNoPermitidaException;

// Representa al técnico encargado de atender los casos.
public class Tecnico extends Usuario {

    private final String especialidad;
    private final int limiteCasos;
    private int casosActivos;

    // Guarda la información y capacidad del técnico.
    public Tecnico(String id, String nombre, String correo,
                   String especialidad, int limiteCasos) {

        super(id, nombre, correo);

        if (especialidad == null || especialidad.isBlank()) {
            throw new IllegalArgumentException("La especialidad es obligatoria");
        }

        if (limiteCasos <= 0) {
            throw new IllegalArgumentException("El límite debe ser mayor que cero");
        }

        this.especialidad = especialidad;
        this.limiteCasos = limiteCasos;
        this.casosActivos = 0;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public int getLimiteCasos() {
        return limiteCasos;
    }

    public int getCasosActivos() {
        return casosActivos;
    }

    // Verifica si el técnico puede recibir otro caso.
    public boolean puedeTomarCaso() {
        return isActivo() && casosActivos < limiteCasos;
    }

    // Aumenta los casos activos del técnico.
    public void asignarCaso() {
        if (!puedeTomarCaso()) {
            throw new AsignacionNoPermitidaException(
                "El técnico no está disponible para recibir más casos"
            );
        }

        casosActivos++;
    }

    // Libera un caso cuando termina su atención.
    public void liberarCaso() {
        if (casosActivos <= 0) {
            throw new AsignacionNoPermitidaException(
                "El técnico no tiene casos activos para liberar"
            );
        }

        casosActivos--;
    }

    // Devuelve el rol del usuario.
    @Override
    public String obtenerRol() {
        return "Técnico";
    }
}

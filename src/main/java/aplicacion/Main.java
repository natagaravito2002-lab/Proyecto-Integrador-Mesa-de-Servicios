
package aplicacion;

import dominio.Solicitante;
import dominio.Tecnico;
import dominio.Coordinador;
import dominio.Prioridad;
import dominio.Solicitud;
import dominio.SolicitudIncidente;

import estrategias.EstrategiaAsignacion;
import estrategias.EstrategiaEscalamiento;
import estrategias.AsignacionMenorCarga;
import estrategias.EscalamientoPorPrioridad;

// Inicia el programa y muestra un ejemplo de funcionamiento.
public class Main {

    public static void main(String[] args) {

        // Selecciona las estrategias mediante sus interfaces.
        EstrategiaAsignacion asignacion = new AsignacionMenorCarga();
        EstrategiaEscalamiento escalamiento = new EscalamientoPorPrioridad();

        MesaServicio mesa = new MesaServicio(asignacion, escalamiento);

        // Crea los usuarios.
        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        Tecnico tecnico = new Tecnico(
            "T001", "Carlos Pérez", "carlos@gmail.com",
            "Soporte de equipos", 5
        );

        Coordinador coordinador = new Coordinador(
            "C001", "Ana Martínez", "ana@gmail.com"
        );

        // Registra los tres tipos de usuarios.
        mesa.registrarUsuario(solicitante);
        mesa.registrarUsuario(tecnico);
        mesa.registrarUsuario(coordinador);

        // Crea una solicitud de incidente.
        Solicitud solicitud = new SolicitudIncidente(
            "SOL001",
            "Equipo no enciende",
            "El computador presenta problemas al iniciar",
            solicitante,
            Prioridad.ALTA,
            "Computador"
        );

        mesa.crearSolicitud(solicitud);

        // Asigna el técnico e inicia la atención.
        mesa.asignarSolicitud("SOL001", coordinador.getNombre());
        mesa.iniciarAtencion("SOL001", tecnico.getNombre());

        // Escala la solicitud y registra la solución.
        mesa.escalarSolicitud(
            "SOL001",
            "El problema requiere mayor atención",
            tecnico.getNombre()
        );

        mesa.resolverSolicitud(
            "SOL001",
            "Se revisó y solucionó la falla del equipo",
            tecnico.getNombre()
        );

        // Cierra la solicitud.
        mesa.cerrarSolicitud("SOL001", coordinador.getNombre());

        // Muestra el resultado del proceso.
        System.out.println("Usuarios registrados: " + mesa.getUsuarios().size());
        System.out.println("Solicitud: " + solicitud.getCodigo());
        System.out.println("Categoría: " + solicitud.obtenerCategoria());
        System.out.println("Estado final: " + solicitud.getEstado());
        System.out.println("Técnico disponible: " + tecnico.puedeTomarCaso());
        System.out.println("Cambios registrados: " + solicitud.getHistorial().size());
    }
}

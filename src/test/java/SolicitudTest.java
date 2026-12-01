
import dominio.Solicitante;
import dominio.Tecnico;
import dominio.Prioridad;
import dominio.Solicitud;
import dominio.SolicitudIncidente;
import dominio.EstadoSolicitud;
import excepciones.SolicitudInvalidaException;
import excepciones.CambioEstadoNoPermitidoException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SolicitudTest {

    @Test
    public void crearSolicitudCorrectamente() {
        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        Solicitud solicitud = new SolicitudIncidente(
            "SOL001", "Equipo no enciende",
            "El computador presenta problemas al iniciar",
            solicitante, Prioridad.ALTA, "Computador"
        );

        assertEquals("SOL001", solicitud.getCodigo());
        assertEquals(Prioridad.ALTA, solicitud.getPrioridad());
        assertEquals(EstadoSolicitud.ABIERTA, solicitud.getEstado());
    }

    @Test
    public void noPermitirTituloVacio() {
        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        assertThrows(SolicitudInvalidaException.class, () -> {
            new SolicitudIncidente(
                "SOL003", "", "El equipo no funciona",
                solicitante, Prioridad.ALTA, "Computador"
            );
        });
    }

    @Test
    public void registrarCambiosEnElHistorial() {
        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        Solicitud solicitud = new SolicitudIncidente(
            "SOL006", "Falla de equipo", "El equipo no enciende",
            solicitante, Prioridad.ALTA, "Computador"
        );

        solicitud.escalar("Requiere mayor atención", "Carlos Pérez");

        assertEquals(1, solicitud.getHistorial().size());
    }

    @Test
    public void noPermitirEscalarUnaSolicitudCerrada() {
        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        Tecnico tecnico = new Tecnico(
            "T001", "Carlos Pérez", "carlos@gmail.com", "Soporte", 2
        );

        Solicitud solicitud = new SolicitudIncidente(
            "SOL007", "Falla de equipo", "El equipo no enciende",
            solicitante, Prioridad.MEDIA, "Computador"
        );

        solicitud.asignarTecnico(tecnico, "Coordinador");
        solicitud.iniciarAtencion("Carlos Pérez");
        solicitud.resolver("Equipo reparado", "Carlos Pérez");
        solicitud.cerrar("Coordinador");

        assertThrows(CambioEstadoNoPermitidoException.class, () -> {
            solicitud.escalar("Necesita atención", "Carlos Pérez");
        });

        assertEquals(EstadoSolicitud.CERRADA, solicitud.getEstado());
    }
}

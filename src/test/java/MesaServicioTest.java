
import aplicacion.MesaServicio;
import dominio.Solicitante;
import dominio.Tecnico;
import dominio.Coordinador;
import dominio.Prioridad;
import dominio.EstadoSolicitud;
import dominio.Solicitud;
import dominio.SolicitudIncidente;
import estrategias.AsignacionMenorCarga;
import estrategias.EscalamientoPorPrioridad;
import excepciones.SolicitudInvalidaException;
import excepciones.AsignacionNoPermitidaException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MesaServicioTest {

    private MesaServicio crearMesa() {
        return new MesaServicio(
            new AsignacionMenorCarga(),
            new EscalamientoPorPrioridad()
        );
    }

    private Solicitud crearSolicitud(String codigo,
                                     Solicitante solicitante,
                                     Prioridad prioridad) {
        return new SolicitudIncidente(
            codigo, "Falla de equipo", "El equipo no enciende",
            solicitante, prioridad, "Computador"
        );
    }

    @Test
    public void registrarLosTresTiposDeUsuarios() {
        MesaServicio mesa = crearMesa();

        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        Tecnico tecnico = new Tecnico(
            "T001", "Carlos Pérez", "carlos@gmail.com", "Soporte", 3
        );

        Coordinador coordinador = new Coordinador(
            "C001", "Ana López", "ana@gmail.com"
        );

        mesa.registrarUsuario(solicitante);
        mesa.registrarUsuario(tecnico);
        mesa.registrarUsuario(coordinador);

        assertEquals(3, mesa.getUsuarios().size());
        assertEquals(1, mesa.getTecnicos().size());
    }

    @Test
    public void crearSolicitudCorrectamente() {
        MesaServicio mesa = crearMesa();

        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        mesa.crearSolicitud(crearSolicitud(
            "SOL010", solicitante, Prioridad.MEDIA
        ));

        assertEquals("SOL010", mesa.consultarSolicitud("SOL010").getCodigo());
    }

    @Test
    public void noPermitirCodigosRepetidos() {
        MesaServicio mesa = crearMesa();

        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        mesa.crearSolicitud(crearSolicitud(
            "SOL010", solicitante, Prioridad.MEDIA
        ));

        assertThrows(SolicitudInvalidaException.class, () -> {
            mesa.crearSolicitud(crearSolicitud(
                "SOL010", solicitante, Prioridad.ALTA
            ));
        });
    }

    @Test
    public void noAsignarSolicitudCuandoNoHayTecnicosDisponibles() {
        MesaServicio mesa = crearMesa();

        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        mesa.crearSolicitud(crearSolicitud(
            "SOL011", solicitante, Prioridad.MEDIA
        ));

        assertThrows(AsignacionNoPermitidaException.class, () -> {
            mesa.asignarSolicitud("SOL011", "Coordinador");
        });
    }

    @Test
    public void consultarSolicitudesPorEstado() {
        MesaServicio mesa = crearMesa();

        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        Tecnico tecnico = new Tecnico(
            "T001", "Carlos Pérez", "carlos@gmail.com", "Soporte", 3
        );

        mesa.registrarTecnico(tecnico);

        mesa.crearSolicitud(crearSolicitud(
            "SOL012", solicitante, Prioridad.MEDIA
        ));

        mesa.asignarSolicitud("SOL012", "Coordinador");
        mesa.iniciarAtencion("SOL012", "Carlos Pérez");

        assertEquals(
            1, mesa.consultarPorEstado(EstadoSolicitud.EN_PROGRESO).size()
        );
    }

    @Test
    public void consultarSolicitudesPorPrioridad() {
        MesaServicio mesa = crearMesa();

        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        mesa.crearSolicitud(crearSolicitud(
            "SOL013", solicitante, Prioridad.ALTA
        ));

        mesa.crearSolicitud(crearSolicitud(
            "SOL014", solicitante, Prioridad.MEDIA
        ));

        assertEquals(1, mesa.consultarPorPrioridad(Prioridad.ALTA).size());
    }
}

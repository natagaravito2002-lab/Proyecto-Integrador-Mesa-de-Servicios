
import dominio.Tecnico;
import dominio.Solicitante;
import dominio.Prioridad;
import dominio.Solicitud;
import dominio.SolicitudIncidente;
import estrategias.AsignacionMenorCarga;
import estrategias.EscalamientoPorPrioridad;
import estrategias.EscalamientoNivelSiguiente;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstrategiasTest {

    private Solicitud crearSolicitud(Prioridad prioridad) {
        Solicitante solicitante = new Solicitante(
            "S001", "Laura Gómez", "laura@gmail.com", "Administrativa"
        );

        return new SolicitudIncidente(
            "SOL020", "Falla de equipo", "El equipo no funciona",
            solicitante, prioridad, "Computador"
        );
    }

    @Test
    public void asignarAlTecnicoConMenorCarga() {
        Tecnico tecnico1 = new Tecnico(
            "T001", "Carlos Pérez", "carlos@gmail.com",
            "Soporte", 5
        );

        Tecnico tecnico2 = new Tecnico(
            "T002", "Ana López", "ana@gmail.com",
            "Redes", 5
        );

        tecnico1.asignarCaso();

        AsignacionMenorCarga estrategia = new AsignacionMenorCarga();

        assertEquals(
            tecnico2,
            estrategia.seleccionarTecnico(List.of(tecnico1, tecnico2))
        );
    }

    @Test
    public void escalarSolicitudesDePrioridadAlta() {
        Solicitud solicitud = crearSolicitud(Prioridad.ALTA);

        EscalamientoPorPrioridad estrategia =
            new EscalamientoPorPrioridad();

        assertTrue(estrategia.debeEscalar(solicitud));
    }

    @Test
    public void noEscalarDosVecesLaMismaSolicitud() {
        Solicitud solicitud = crearSolicitud(Prioridad.MEDIA);

        EscalamientoNivelSiguiente estrategia =
            new EscalamientoNivelSiguiente();

        assertTrue(estrategia.debeEscalar(solicitud));

        solicitud.escalar("Requiere mayor atención", "Carlos Pérez");

        assertFalse(estrategia.debeEscalar(solicitud));
    }
}


import dominio.Tecnico;
import excepciones.AsignacionNoPermitidaException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TecnicoTest {

    @Test
    public void tecnicoDisponibleAlCrear() {
        Tecnico tecnico = new Tecnico(
            "T001", "Carlos Pérez", "carlos@gmail.com",
            "Soporte de equipos", 2
        );

        assertTrue(tecnico.puedeTomarCaso());
    }

    @Test
    public void tecnicoNoPuedeSuperarLimiteDeCasos() {
        Tecnico tecnico = new Tecnico(
            "T001", "Carlos Pérez", "carlos@gmail.com",
            "Soporte de equipos", 1
        );

        tecnico.asignarCaso();

        assertFalse(tecnico.puedeTomarCaso());

        assertThrows(AsignacionNoPermitidaException.class, () -> {
            tecnico.asignarCaso();
        });
    }

    @Test
    public void liberarCasoPermiteNuevaAsignacion() {
        Tecnico tecnico = new Tecnico(
            "T001", "Carlos Pérez", "carlos@gmail.com",
            "Soporte de equipos", 1
        );

        tecnico.asignarCaso();
        tecnico.liberarCaso();

        assertTrue(tecnico.puedeTomarCaso());
    }
}

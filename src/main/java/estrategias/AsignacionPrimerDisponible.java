package estrategias;

import dominio.Tecnico;
import java.util.List;

// Selecciona el primer técnico disponible.
public class AsignacionPrimerDisponible implements EstrategiaAsignacion {

    @Override
    public Tecnico seleccionarTecnico(List<Tecnico> tecnicos) {

        for (Tecnico tecnico : tecnicos) {

            if (tecnico.puedeTomarCaso()) {
                return tecnico;
            }
        }

        return null;
    }
}

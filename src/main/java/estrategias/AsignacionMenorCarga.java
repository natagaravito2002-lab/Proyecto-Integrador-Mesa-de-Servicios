package estrategias;

import dominio.Tecnico;
import java.util.List;

// Selecciona al técnico con menos casos activos.
public class AsignacionMenorCarga implements EstrategiaAsignacion {

    @Override
    public Tecnico seleccionarTecnico(List<Tecnico> tecnicos) {

        Tecnico seleccionado = null;

        for (Tecnico tecnico : tecnicos) {

            if (tecnico.puedeTomarCaso()) {

                if (seleccionado == null
                        || tecnico.getCasosActivos()
                        < seleccionado.getCasosActivos()) {

                    seleccionado = tecnico;
                }
            }
        }

        return seleccionado;
    }
}

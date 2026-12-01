package estrategias;

import dominio.Tecnico;
import java.util.List;

// Define cómo se selecciona un técnico.
public interface EstrategiaAsignacion {

    Tecnico seleccionarTecnico(List<Tecnico> tecnicos);
}

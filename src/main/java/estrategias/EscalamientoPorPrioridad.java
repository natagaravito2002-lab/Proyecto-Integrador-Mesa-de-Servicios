package estrategias;

import dominio.Prioridad;
import dominio.Solicitud;

// Evalúa el escalamiento según la prioridad.
public class EscalamientoPorPrioridad implements EstrategiaEscalamiento {

    @Override
    public boolean debeEscalar(Solicitud solicitud) {

        return solicitud != null
                && (solicitud.getPrioridad() == Prioridad.ALTA
                || solicitud.getPrioridad() == Prioridad.CRITICA);
    }
}

package estrategias;

import dominio.Solicitud;

// Define cuándo se puede escalar una solicitud.
public interface EstrategiaEscalamiento {

    boolean debeEscalar(Solicitud solicitud);
}


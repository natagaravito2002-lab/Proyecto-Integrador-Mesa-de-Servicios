package estrategias;

import dominio.Solicitud;

// Verifica si la solicitud puede pasar a su primer nivel de escalamiento.
public class EscalamientoNivelSiguiente implements EstrategiaEscalamiento {

    @Override
    public boolean debeEscalar(Solicitud solicitud) {

        return solicitud != null
                && solicitud.getNivelEscalamiento() == 0;
    }
}

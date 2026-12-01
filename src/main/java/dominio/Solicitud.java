
package dominio;

import java.util.ArrayList;
import java.util.List;
import excepciones.SolicitudInvalidaException;
import excepciones.AsignacionNoPermitidaException;
import excepciones.CambioEstadoNoPermitidoException;

// Contiene los datos y operaciones comunes de las solicitudes.
public abstract class Solicitud {

    private final String codigo;
    private final String titulo;
    private final String descripcion;
    private final Solicitante solicitante;
    private final Prioridad prioridad;
    private final List<HistorialCambio> historial;

    private EstadoSolicitud estado;
    private Tecnico tecnico;
    private int nivelEscalamiento;
    private String solucion;

    // Valida y guarda los datos iniciales de la solicitud.
    public Solicitud(String codigo, String titulo, String descripcion,
                     Solicitante solicitante, Prioridad prioridad) {

        if (codigo == null || codigo.isBlank()
                || titulo == null || titulo.isBlank()
                || descripcion == null || descripcion.isBlank()
                || solicitante == null || !solicitante.isActivo()
                || prioridad == null) {

            throw new SolicitudInvalidaException(
                "Los datos de la solicitud no son válidos"
            );
        }

        this.codigo = codigo;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.prioridad = prioridad;
        this.estado = EstadoSolicitud.ABIERTA;
        this.nivelEscalamiento = 0;
        this.solucion = null;
        this.tecnico = null;
        this.historial = new ArrayList<>();
    }

    // Permiten consultar los datos de la solicitud.
    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Solicitante getSolicitante() {
        return solicitante;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public EstadoSolicitud getEstado() {
        return estado;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public int getNivelEscalamiento() {
        return nivelEscalamiento;
    }

    public String getSolucion() {
        return solucion;
    }

    public List<HistorialCambio> getHistorial() {
        return List.copyOf(historial);
    }

    // Asigna o cambia el técnico encargado de la solicitud.
    public void asignarTecnico(Tecnico nuevoTecnico, String responsable) {

        if (estado == EstadoSolicitud.RESUELTA
                || estado == EstadoSolicitud.CERRADA) {
            throw new AsignacionNoPermitidaException(
                "No se puede asignar una solicitud finalizada"
            );
        }

        if (nuevoTecnico == null || !nuevoTecnico.puedeTomarCaso()) {
            throw new AsignacionNoPermitidaException(
                "El técnico no está disponible"
            );
        }

        if (tecnico == nuevoTecnico) {
            throw new AsignacionNoPermitidaException(
                "La solicitud ya está asignada a ese técnico"
            );
        }

        HistorialCambio cambio = prepararCambio(
            "Solicitud asignada al técnico " + nuevoTecnico.getNombre(),
            responsable
        );

        nuevoTecnico.asignarCaso();

        if (tecnico != null) {
            tecnico.liberarCaso();
        }

        this.tecnico = nuevoTecnico;
        historial.add(cambio);
    }

    // Inicia la atención de una solicitud asignada.
    public void iniciarAtencion(String responsable) {

        if (estado != EstadoSolicitud.ABIERTA || tecnico == null) {
            throw new CambioEstadoNoPermitidoException(
                "La solicitud debe estar abierta y asignada"
            );
        }

        HistorialCambio cambio = prepararCambio(
            "Solicitud en proceso de atención", responsable
        );

        estado = EstadoSolicitud.EN_PROGRESO;
        historial.add(cambio);
    }

    // Escala una solicitud que necesita mayor atención.
    public void escalar(String motivo, String responsable) {

        if (estado != EstadoSolicitud.ABIERTA
                && estado != EstadoSolicitud.EN_PROGRESO) {
            throw new CambioEstadoNoPermitidoException(
                "No se puede escalar en el estado actual"
            );
        }

        if (motivo == null || motivo.isBlank()) {
            throw new SolicitudInvalidaException(
                "El motivo del escalamiento es obligatorio"
            );
        }

        HistorialCambio cambio = prepararCambio(
            "Solicitud escalada: " + motivo, responsable
        );

        nivelEscalamiento++;
        estado = EstadoSolicitud.ESCALADA;
        historial.add(cambio);
    }

    // Registra la solución y finaliza la atención.
    public void resolver(String solucion, String responsable) {

        if (estado != EstadoSolicitud.EN_PROGRESO
                && estado != EstadoSolicitud.ESCALADA) {
            throw new CambioEstadoNoPermitidoException(
                "La solicitud no se puede resolver en su estado actual"
            );
        }

        if (solucion == null || solucion.isBlank()) {
            throw new SolicitudInvalidaException(
                "Debe registrar una solución"
            );
        }

        HistorialCambio cambio = prepararCambio(
            "Solicitud resuelta", responsable
        );

        if (tecnico != null) {
            tecnico.liberarCaso();
        }

        this.solucion = solucion;
        estado = EstadoSolicitud.RESUELTA;
        tecnico = null;
        historial.add(cambio);
    }

    // Cierra una solicitud que ya fue resuelta.
    public void cerrar(String responsable) {

        if (estado != EstadoSolicitud.RESUELTA
                || solucion == null || solucion.isBlank()) {
            throw new CambioEstadoNoPermitidoException(
                "La solicitud debe estar resuelta para poder cerrarse"
            );
        }

        HistorialCambio cambio = prepararCambio(
            "Solicitud cerrada", responsable
        );

        estado = EstadoSolicitud.CERRADA;
        historial.add(cambio);
    }

    // Prepara el registro antes de modificar la solicitud.
    private HistorialCambio prepararCambio(String descripcion,
                                           String responsable) {
        return new HistorialCambio(descripcion, responsable);
    }

    // Cada tipo de solicitud define su categoría.
    public abstract String obtenerCategoria();
}


package aplicacion;

import dominio.Usuario;
import dominio.Solicitud;
import dominio.Tecnico;
import dominio.EstadoSolicitud;
import dominio.Prioridad;
import estrategias.EstrategiaAsignacion;
import estrategias.EstrategiaEscalamiento;
import excepciones.SolicitudInvalidaException;
import excepciones.AsignacionNoPermitidaException;
import excepciones.CambioEstadoNoPermitidoException;

import java.util.ArrayList;
import java.util.List;

// Administra las operaciones de la mesa de servicios.
public class MesaServicio {

    private final List<Usuario> usuarios;
    private final List<Solicitud> solicitudes;
    private final List<Tecnico> tecnicos;
    private final EstrategiaAsignacion estrategiaAsignacion;
    private final EstrategiaEscalamiento estrategiaEscalamiento;

    // Inicializa las listas y las estrategias.
    public MesaServicio(EstrategiaAsignacion estrategiaAsignacion,
                        EstrategiaEscalamiento estrategiaEscalamiento) {

        if (estrategiaAsignacion == null || estrategiaEscalamiento == null) {
            throw new IllegalArgumentException("Las estrategias son obligatorias");
        }

        this.usuarios = new ArrayList<>();
        this.solicitudes = new ArrayList<>();
        this.tecnicos = new ArrayList<>();
        this.estrategiaAsignacion = estrategiaAsignacion;
        this.estrategiaEscalamiento = estrategiaEscalamiento;
    }

    // Registra cualquier tipo de usuario.
    public void registrarUsuario(Usuario usuario) {

        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }

        for (Usuario registrado : usuarios) {
            if (registrado.getId().equals(usuario.getId())) {
                throw new IllegalArgumentException("El usuario ya está registrado");
            }
        }

        usuarios.add(usuario);

        if (usuario instanceof Tecnico) {
            tecnicos.add((Tecnico) usuario);
        }
    }

    // Mantiene el registro de técnicos.
    public void registrarTecnico(Tecnico tecnico) {
        registrarUsuario(tecnico);
    }

    // Registra una nueva solicitud.
    public void crearSolicitud(Solicitud solicitud) {

        if (solicitud == null) {
            throw new SolicitudInvalidaException(
                "La solicitud no puede ser nula"
            );
        }

        for (Solicitud registrada : solicitudes) {
            if (registrada.getCodigo().equals(solicitud.getCodigo())) {
                throw new SolicitudInvalidaException(
                    "Ya existe una solicitud con ese código"
                );
            }
        }

        solicitudes.add(solicitud);
    }

    // Asigna un técnico según la estrategia seleccionada.
    public void asignarSolicitud(String codigo, String responsable) {

        Solicitud solicitud = consultarSolicitud(codigo);

        Tecnico tecnico = estrategiaAsignacion.seleccionarTecnico(tecnicos);

        if (tecnico == null || !tecnicos.contains(tecnico)) {
            throw new AsignacionNoPermitidaException(
                "No hay técnicos disponibles o registrados"
            );
        }

        solicitud.asignarTecnico(tecnico, responsable);
    }

    // Cambia el técnico encargado de una solicitud.
    public void reasignarSolicitud(String codigo, Tecnico nuevoTecnico,
                                   String responsable) {

        Solicitud solicitud = consultarSolicitud(codigo);

        if (nuevoTecnico == null || !tecnicos.contains(nuevoTecnico)) {
            throw new AsignacionNoPermitidaException(
                "El técnico no está registrado en la mesa de servicios"
            );
        }

        solicitud.asignarTecnico(nuevoTecnico, responsable);
    }

    // Inicia la atención de una solicitud.
    public void iniciarAtencion(String codigo, String responsable) {

        Solicitud solicitud = consultarSolicitud(codigo);
        solicitud.iniciarAtencion(responsable);
    }

    // Escala una solicitud si cumple la estrategia seleccionada.
    public void escalarSolicitud(String codigo, String motivo,
                                 String responsable) {

        Solicitud solicitud = consultarSolicitud(codigo);

        if (!estrategiaEscalamiento.debeEscalar(solicitud)) {
            throw new CambioEstadoNoPermitidoException(
                "La solicitud no cumple las condiciones para escalarse"
            );
        }

        solicitud.escalar(motivo, responsable);
    }

    // Registra la solución de una solicitud.
    public void resolverSolicitud(String codigo, String solucion,
                                  String responsable) {

        Solicitud solicitud = consultarSolicitud(codigo);
        solicitud.resolver(solucion, responsable);
    }

    // Cierra una solicitud que ya fue resuelta.
    public void cerrarSolicitud(String codigo, String responsable) {

        Solicitud solicitud = consultarSolicitud(codigo);
        solicitud.cerrar(responsable);
    }

    // Busca una solicitud por su código.
    public Solicitud consultarSolicitud(String codigo) {

        if (codigo == null || codigo.isBlank()) {
            throw new SolicitudInvalidaException(
                "El código de la solicitud es obligatorio"
            );
        }

        for (Solicitud solicitud : solicitudes) {
            if (solicitud.getCodigo().equals(codigo)) {
                return solicitud;
            }
        }

        throw new SolicitudInvalidaException(
            "No se encontró la solicitud"
        );
    }

    // Consulta solicitudes por estado.
    public List<Solicitud> consultarPorEstado(EstadoSolicitud estado) {

        if (estado == null) {
            throw new SolicitudInvalidaException(
                "El estado de la solicitud es obligatorio"
            );
        }

        List<Solicitud> resultado = new ArrayList<>();

        for (Solicitud solicitud : solicitudes) {
            if (solicitud.getEstado() == estado) {
                resultado.add(solicitud);
            }
        }

        return List.copyOf(resultado);
    }

    // Consulta solicitudes por prioridad.
    public List<Solicitud> consultarPorPrioridad(Prioridad prioridad) {

        if (prioridad == null) {
            throw new SolicitudInvalidaException(
                "La prioridad es obligatoria"
            );
        }

        List<Solicitud> resultado = new ArrayList<>();

        for (Solicitud solicitud : solicitudes) {
            if (solicitud.getPrioridad() == prioridad) {
                resultado.add(solicitud);
            }
        }

        return List.copyOf(resultado);
    }

    // Consulta solicitudes de un solicitante.
    public List<Solicitud> consultarPorSolicitante(String idSolicitante) {

        if (idSolicitante == null || idSolicitante.isBlank()) {
            throw new SolicitudInvalidaException(
                "El ID del solicitante es obligatorio"
            );
        }

        List<Solicitud> resultado = new ArrayList<>();

        for (Solicitud solicitud : solicitudes) {
            if (solicitud.getSolicitante().getId().equals(idSolicitante)) {
                resultado.add(solicitud);
            }
        }

        return List.copyOf(resultado);
    }

    // Devuelve los usuarios registrados.
    public List<Usuario> getUsuarios() {
        return List.copyOf(usuarios);
    }

    // Devuelve las solicitudes registradas.
    public List<Solicitud> getSolicitudes() {
        return List.copyOf(solicitudes);
    }

    // Devuelve los técnicos registrados.
    public List<Tecnico> getTecnicos() {
        return List.copyOf(tecnicos);
    }
}

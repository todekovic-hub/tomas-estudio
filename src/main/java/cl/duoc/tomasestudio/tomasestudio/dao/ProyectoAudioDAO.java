package cl.duoc.tomasestudio.tomasestudio.dao;

import cl.duoc.tomasestudio.tomasestudio.model.Artista;
import cl.duoc.tomasestudio.tomasestudio.model.EstadoProyecto;
import cl.duoc.tomasestudio.tomasestudio.model.GrabacionSesion;
import cl.duoc.tomasestudio.tomasestudio.model.MezclaMaster;
import cl.duoc.tomasestudio.tomasestudio.model.ProyectoAudio;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProyectoAudioDAO {

    private static final int MAX_PROYECTOS_POR_ARTISTA = 4;
    private static final int MAX_SIN_ENTREGAR_POR_TIPO = 10;

    public void guardar(ProyectoAudio proyecto) throws SQLException {
        if (proyecto == null || proyecto.getArtista() == null) {
            throw new IllegalArgumentException("Debe seleccionar un artista válido");
        }

        int totalArtista = contarProyectosPorArtista(proyecto.getArtista().getId());
        if (totalArtista >= MAX_PROYECTOS_POR_ARTISTA) {
            throw new IllegalStateException("Rechazado: el artista ya alcanzó el máximo de "
                    + MAX_PROYECTOS_POR_ARTISTA + " proyectos permitidos.");
        }

        String tipo;
        if (proyecto instanceof MezclaMaster) {
            tipo = "MEZCLA_MASTER";
        } else if (proyecto instanceof GrabacionSesion) {
            tipo = "GRABACION_SESION";
        } else {
            throw new IllegalArgumentException("Tipo de proyecto no soportado");
        }

        if (proyecto.getEstado() != EstadoProyecto.ENTREGADO) {
            int activosTipo = contarNoEntregadosPorTipo(tipo);
            if (activosTipo >= MAX_SIN_ENTREGAR_POR_TIPO) {
                throw new IllegalStateException("Rechazado: se alcanzó la capacidad máxima de "
                        + MAX_SIN_ENTREGAR_POR_TIPO + " proyectos sin entregar para " + tipo + ".");
            }
        }

        String sql = "INSERT INTO proyectos_audio ("
                + "codigo, titulo, artista_id, tipo_proyecto, estado, fecha_entrega, "
                + "horas_estimadas, tarifa_hora, cantidad_pistas, formato_salida, sala, ingeniero_residente"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, proyecto.getCodigo());
            ps.setString(2, proyecto.getTitulo());
            ps.setInt(3, proyecto.getArtista().getId());
            ps.setString(4, tipo);
            ps.setString(5, proyecto.getEstado().name());
            ps.setDate(6, proyecto.getFechaEntrega() != null ? Date.valueOf(proyecto.getFechaEntrega()) : null);
            ps.setInt(7, proyecto.getHorasEstimadas());
            ps.setDouble(8, proyecto.getTarifaHora());

            if (proyecto instanceof MezclaMaster mezcla) {
                ps.setInt(9, mezcla.getCantidadPistas());
                ps.setString(10, mezcla.getFormatoSalida());
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.BOOLEAN);
            } else {
                GrabacionSesion sesion = (GrabacionSesion) proyecto;
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.VARCHAR);
                ps.setString(11, sesion.getSala());
                ps.setBoolean(12, sesion.isIngenieroResidente());
            }

            ps.executeUpdate();
        }
    }

    public int contarProyectosPorArtista(int artistaId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM proyectos_audio WHERE artista_id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, artistaId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public int contarNoEntregadosPorTipo(String tipoProyecto) throws SQLException {
        String sql = "SELECT COUNT(*) FROM proyectos_audio WHERE tipo_proyecto = ? AND estado <> ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tipoProyecto);
            ps.setString(2, EstadoProyecto.ENTREGADO.name());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public List<ProyectoAudio> listarTodos() throws SQLException {
        List<ProyectoAudio> proyectos = new ArrayList<>();
        String sql = "SELECT p.id, p.codigo, p.titulo, p.tipo_proyecto, p.estado, p.fecha_entrega, "
                + "p.horas_estimadas, p.tarifa_hora, p.cantidad_pistas, p.formato_salida, "
                + "p.sala, p.ingeniero_residente, "
                + "a.id AS artista_id, a.rut, a.nombre_artistico, a.contacto "
                + "FROM proyectos_audio p "
                + "JOIN artistas a ON p.artista_id = a.id "
                + "ORDER BY p.id DESC";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Artista artista = new Artista(
                        rs.getInt("artista_id"),
                        rs.getString("rut"),
                        rs.getString("nombre_artistico"),
                        rs.getString("contacto")
                );

                EstadoProyecto estado = EstadoProyecto.valueOf(rs.getString("estado"));
                Date fechaSql = rs.getDate("fecha_entrega");
                var fechaEntrega = fechaSql != null ? fechaSql.toLocalDate() : null;
                String tipo = rs.getString("tipo_proyecto");

                ProyectoAudio proyecto;
                if ("MEZCLA_MASTER".equalsIgnoreCase(tipo)) {
                    proyecto = new MezclaMaster(
                            rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("titulo"),
                            artista,
                            estado,
                            fechaEntrega,
                            rs.getInt("horas_estimadas"),
                            rs.getDouble("tarifa_hora"),
                            rs.getInt("cantidad_pistas"),
                            rs.getString("formato_salida")
                    );
                } else {
                    proyecto = new GrabacionSesion(
                            rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("titulo"),
                            artista,
                            estado,
                            fechaEntrega,
                            rs.getInt("horas_estimadas"),
                            rs.getDouble("tarifa_hora"),
                            rs.getString("sala"),
                            rs.getBoolean("ingeniero_residente")
                    );
                }
                proyectos.add(proyecto);
            }
        }
        return proyectos;
    }
}
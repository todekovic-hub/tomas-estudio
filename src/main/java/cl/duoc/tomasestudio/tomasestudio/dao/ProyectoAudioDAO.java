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

    public void guardar(ProyectoAudio proyecto) throws SQLException {
        String sql = "INSERT INTO proyectos_audio ("
                + "titulo, artista_id, tipo_proyecto, estado, fecha_entrega, precio_base, "
                + "cantidad_pistas, formato_salida, horas_estudio, sala_asignada"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, proyecto.getTitulo());
            ps.setInt(2, proyecto.getArtista().getId()); // vincula con el artista en bd

            if (proyecto instanceof MezclaMaster mezcla) {
                ps.setString(3, "MEZCLA_MASTER");
                ps.setString(4, proyecto.getEstado().name());
                ps.setDate(5, proyecto.getFechaEntrega() != null ? Date.valueOf(proyecto.getFechaEntrega()) : null);
                ps.setDouble(6, proyecto.getPrecioBase());
                ps.setInt(7, mezcla.getCantidadPistas());
                ps.setString(8, mezcla.getFormatoSalida());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.VARCHAR);
            } else if (proyecto instanceof GrabacionSesion sesion) {
                ps.setString(3, "GRABACION_SESION");
                ps.setString(4, proyecto.getEstado().name());
                ps.setDate(5, proyecto.getFechaEntrega() != null ? Date.valueOf(proyecto.getFechaEntrega()) : null);
                ps.setDouble(6, proyecto.getPrecioBase());
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.VARCHAR);
                ps.setInt(9, sesion.getHorasEstudio());
                ps.setString(10, sesion.getSalaAsignada());
            }

            ps.executeUpdate();
        }
    }

    public List<ProyectoAudio> listarTodos() throws SQLException {
        List<ProyectoAudio> proyectos = new ArrayList<>();
        String sql = "SELECT p.id, p.titulo, p.tipo_proyecto, p.estado, p.fecha_entrega, p.precio_base, "
                + "p.cantidad_pistas, p.formato_salida, p.horas_estudio, p.sala_asignada, "
                + "a.id AS artista_id, a.nombre_artistico, a.estilo_musical "
                + "FROM proyectos_audio p "
                + "JOIN artistas a ON p.artista_id = a.id";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Artista artista = new Artista(
                        rs.getInt("artista_id"),
                        rs.getString("nombre_artistico"),
                        rs.getString("estilo_musical")
                );

                EstadoProyecto estado = EstadoProyecto.valueOf(rs.getString("estado"));
                Date fechaSql = rs.getDate("fecha_entrega");
                var fechaEntrega = fechaSql != null ? fechaSql.toLocalDate() : null;
                String tipo = rs.getString("tipo_proyecto");

                ProyectoAudio proyecto;
                if ("MEZCLA_MASTER".equalsIgnoreCase(tipo)) {
                    proyecto = new MezclaMaster(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            artista,
                            estado,
                            fechaEntrega,
                            rs.getDouble("precio_base"),
                            rs.getInt("cantidad_pistas"),
                            rs.getString("formato_salida")
                    );
                } else {
                    proyecto = new GrabacionSesion(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            artista,
                            estado,
                            fechaEntrega,
                            rs.getDouble("precio_base"),
                            rs.getInt("horas_estudio"),
                            rs.getString("sala_asignada")
                    );
                }

                proyectos.add(proyecto); // agrega cada proyecto a la lista
            }
        }
        return proyectos;
    }
}
package cl.duoc.tomasestudio.tomasestudio.dao;

import cl.duoc.tomasestudio.tomasestudio.model.Artista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArtistaDAO {

    public void guardar(Artista artista) throws SQLException {
        String sql = "INSERT INTO artistas (rut, nombre_artistico, contacto) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, artista.getRut());
            ps.setString(2, artista.getNombreArtistico());
            ps.setString(3, artista.getContacto());
            ps.executeUpdate();
        }
    }

    public List<Artista> listarTodos() throws SQLException {
        List<Artista> artistas = new ArrayList<>();
        String sql = "SELECT id, rut, nombre_artistico, contacto FROM artistas ORDER BY id";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                artistas.add(new Artista(
                        rs.getInt("id"),
                        rs.getString("rut"),
                        rs.getString("nombre_artistico"),
                        rs.getString("contacto")
                ));
            }
        }
        return artistas;
    }

    public Artista buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, rut, nombre_artistico, contacto FROM artistas WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Artista(
                            rs.getInt("id"),
                            rs.getString("rut"),
                            rs.getString("nombre_artistico"),
                            rs.getString("contacto")
                    );
                }
            }
        }
        return null;
    }
}
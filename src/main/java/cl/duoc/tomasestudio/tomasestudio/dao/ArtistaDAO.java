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
        String sql = "INSERT INTO artista (nombre_artistico, estilo_musical) VALUES (?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
        PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, artista.getNombreArtistico());
            ps.setString(2, artista.getEstiloMusical());
            ps.executeUpdate();
        }
    }
    public List<Artista> listarTodos() throws SQLException {
        List<Artista> artistas = new ArrayList<>();
        String sql = "SELECT id, nombre_artistico, estilo_musical FROM artista";

        try (Connection con = ConexionBD.obtenerConexion();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Artista artista = new Artista(
                        rs.getInt("id"),
                        rs.getString("nombre_artistico"),
                        rs.getString("estilo_musical")
                );
                artistas.add(artista); //agrega cada uno a la lista artistas
            }
        }
        return artistas;
    }

    public Artista buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre_artistico, estilo_musical FROM artistas WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Artista(
                            rs.getInt("id"),
                            rs.getString("nombre_artistico"),
                            rs.getString("estilo_musical")
                    );
                }
            }
        }
        return null;
    }
}

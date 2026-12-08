package cl.duoc.tomasestudio.tomasestudio.model;

public class Artista {
    private int id;
    private String nombreArtistico;
    private String estiloMusical;

    public Artista(int id, String nombreArtistico, String estiloMusical) {
        this.id = id;
        this.nombreArtistico = nombreArtistico;
        this.estiloMusical = estiloMusical;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreArtistico() {
        return nombreArtistico;
    }

    public void setNombreArtistico(String nombreArtistico) {
        this.nombreArtistico = nombreArtistico;
    }

    public String getEstiloMusical() {
        return estiloMusical;
    }

    public void setEstiloMusical(String estiloMusical) {
        this.estiloMusical = estiloMusical;
    }

    @Override
    public String toString() {
        return nombreArtistico;
    }
}

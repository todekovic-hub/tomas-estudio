package cl.duoc.tomasestudio.tomasestudio.model;

public class Artista {
    private int id;
    private String rut;
    private String nombreArtistico;
    private String contacto;

    public Artista() {
    }

    public Artista(int id, String rut, String nombreArtistico, String contacto) {
        this.id = id;
        this.rut = rut;
        this.nombreArtistico = nombreArtistico;
        this.contacto = contacto;
    }

    public Artista(String rut, String nombreArtistico, String contacto) {
        this.rut = rut;
        this.nombreArtistico = nombreArtistico;
        this.contacto = contacto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombreArtistico() {
        return nombreArtistico;
    }

    public void setNombreArtistico(String nombreArtistico) {
        this.nombreArtistico = nombreArtistico;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    @Override
    public String toString() {
        return nombreArtistico + (rut != null && !rut.isBlank() ? " (" + rut + ")" : "");
    }
}
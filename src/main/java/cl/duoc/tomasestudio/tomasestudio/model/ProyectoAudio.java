package cl.duoc.tomasestudio.tomasestudio.model;

import java.time.LocalDate;

public abstract class ProyectoAudio implements Exportable {
    private int id; // pk en la base de datos
    private String titulo; // nombre del proyecto
    private Artista artista; // artista dueño del proyecto
    private EstadoProyecto estado; // estado actual
    private LocalDate fechaEntrega; // fecha limite de entrega
    private double precioBase; // tarifa inicial (antes de extras)

    protected ProyectoAudio() { //constructor vacio para cargarlo desde la bd

    }

    protected ProyectoAudio(int id, String titulo, Artista artista, EstadoProyecto estado, LocalDate fechaEntrega, double precioBase) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.estado = estado;
        this.fechaEntrega = fechaEntrega;
        this.precioBase = precioBase;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    public EstadoProyecto getEstado() {
        return estado;
    }

    public void setEstado(EstadoProyecto estado) {
        this.estado = estado;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        if  (precioBase < 0){
            throw new IllegalArgumentException("Precio no puede ser negativo");
        }
        this.precioBase = precioBase;
    }

    public abstract double calcularPresupuesto(); // Dejamos vacio para que cada clase hija lo implemente segun su necesidad.
}

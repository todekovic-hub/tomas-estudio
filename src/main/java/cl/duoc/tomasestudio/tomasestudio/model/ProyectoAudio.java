package cl.duoc.tomasestudio.tomasestudio.model;

import java.time.LocalDate;

public abstract class ProyectoAudio implements Exportable {
    private int id;
    private String codigo;
    private String titulo;
    private Artista artista;
    private EstadoProyecto estado;
    private LocalDate fechaEntrega;
    private int horasEstimadas;
    private double tarifaHora;

    protected ProyectoAudio() {
    }

    protected ProyectoAudio(int id, String codigo, String titulo, Artista artista,
                            EstadoProyecto estado, LocalDate fechaEntrega,
                            int horasEstimadas, double tarifaHora) {
        this.id = id;
        setCodigo(codigo);
        setTitulo(titulo);
        this.artista = artista;
        this.estado = estado != null ? estado : EstadoProyecto.COTIZADO;
        this.fechaEntrega = fechaEntrega;
        setHorasEstimadas(horasEstimadas);
        setTarifaHora(tarifaHora);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || !codigo.trim().matches("PRJ-\\d{3,}")) {
            throw new IllegalArgumentException("El código debe tener formato PRJ-NNN (ej: PRJ-101)");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().length() < 3 || titulo.trim().length() > 80) {
            throw new IllegalArgumentException("El título debe tener entre 3 y 80 caracteres");
        }
        this.titulo = titulo.trim();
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

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setHorasEstimadas(int horasEstimadas) {
        if (horasEstimadas < 1 || horasEstimadas > 120) {
            throw new IllegalArgumentException("Las horas estimadas deben estar entre 1 y 120");
        }
        this.horasEstimadas = horasEstimadas;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(double tarifaHora) {
        if (tarifaHora < 10000 || tarifaHora > 250000) {
            throw new IllegalArgumentException("La tarifa por hora debe estar entre $10.000 y $250.000");
        }
        this.tarifaHora = tarifaHora;
    }

    public abstract double calcularCostoEstimado();
}
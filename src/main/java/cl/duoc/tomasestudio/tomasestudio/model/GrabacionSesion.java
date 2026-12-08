package cl.duoc.tomasestudio.tomasestudio.model;

import java.time.LocalDate;

public class GrabacionSesion extends ProyectoAudio {
    private int horasEstudio;
    private String salaAsignada;

    public GrabacionSesion() {

    }

    public GrabacionSesion(int id, String titulo, Artista artista, EstadoProyecto estado, LocalDate fechaEntrega, double precioBase, int horasEstudio, String salaAsignada) {
        super(id, titulo, artista, estado, fechaEntrega, precioBase);
        this.horasEstudio = horasEstudio;
        this.salaAsignada = salaAsignada;
    }

    public int getHorasEstudio() {
        return horasEstudio;
    }

    public void setHorasEstudio(int horasEstudio) {
        this.horasEstudio = horasEstudio;
    }

    public String getSalaAsignada() {
        return salaAsignada;
    }

    public void setSalaAsignada(String salaAsignada) {
        this.salaAsignada = salaAsignada;
    }

    @Override
    public double calcularPresupuesto() {
        return getPrecioBase() + (horasEstudio*18000.0);
    }

    @Override
    public String exportarResumen() {
        return "Grabacion: " + getTitulo() + " | Horas: " + horasEstudio
                + " | Sala: " + salaAsignada + " | Total: $" + calcularPresupuesto();
    }
}

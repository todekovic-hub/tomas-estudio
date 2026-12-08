package cl.duoc.tomasestudio.tomasestudio.model;

import java.time.LocalDate;

public class MezclaMaster extends ProyectoAudio{

    private int cantidadPistas;
    private String formatoSalida;

    public MezclaMaster() { // vacio para llenar despues desde una bd

    }

    public MezclaMaster(int id, String titulo, Artista artista, EstadoProyecto estado, LocalDate fechaEntrega, double precioBase, int cantidadPistas, String formatoSalida) {
        super(id, titulo, artista, estado, fechaEntrega, precioBase);
        this.cantidadPistas = cantidadPistas;
        this.formatoSalida = formatoSalida;
    }

    public int getCantidadPistas() {
        return cantidadPistas;
    }

    public void setCantidadPistas(int cantidadPistas) {
        this.cantidadPistas = cantidadPistas;
    }

    public String getFormatoSalida() {
        return formatoSalida;
    }

    public void setFormatoSalida(String formatoSalida) {
        this.formatoSalida = formatoSalida;
    }

    @Override
    public double calcularPresupuesto() {
        return getPrecioBase() + (cantidadPistas * 2500.0); // suma extra segun pistas
    }

    @Override
    public String exportarResumen() {
        return "Mezcla/Master: " + getTitulo() + " | Pistas: " + cantidadPistas
                + " | Formato: " + formatoSalida + " | Total: $" + calcularPresupuesto(); // texto resumen

    }

}

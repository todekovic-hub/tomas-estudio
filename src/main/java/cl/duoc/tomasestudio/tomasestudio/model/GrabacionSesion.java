package cl.duoc.tomasestudio.tomasestudio.model;

import java.time.LocalDate;
import java.util.Set;

public class GrabacionSesion extends ProyectoAudio {
    private static final Set<String> SALAS_VALIDAS = Set.of("SALA A", "SALA B", "VOCAL BOOTH");

    private String sala;
    private boolean ingenieroResidente;

    public GrabacionSesion() {
    }

    public GrabacionSesion(int id, String codigo, String titulo, Artista artista,
                           EstadoProyecto estado, LocalDate fechaEntrega,
                           int horasEstimadas, double tarifaHora,
                           String sala, boolean ingenieroResidente) {
        super(id, codigo, titulo, artista, estado, fechaEntrega, horasEstimadas, tarifaHora);
        setSala(sala);
        this.ingenieroResidente = ingenieroResidente;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        String normalizada = sala != null ? sala.trim().toUpperCase() : "";
        if (!SALAS_VALIDAS.contains(normalizada)) {
            throw new IllegalArgumentException("Sala no válida (Sala A, Sala B o Vocal booth)");
        }
        if ("VOCAL BOOTH".equals(normalizada)) {
            this.sala = "Vocal booth";
        } else if ("SALA A".equals(normalizada)) {
            this.sala = "Sala A";
        } else {
            this.sala = "Sala B";
        }
    }

    public boolean isIngenieroResidente() {
        return ingenieroResidente;
    }

    public void setIngenieroResidente(boolean ingenieroResidente) {
        this.ingenieroResidente = ingenieroResidente;
    }

    @Override
    public double calcularCostoEstimado() {
        double recargoIngeniero = ingenieroResidente ? 15000.0 : 0.0;
        return (getHorasEstimadas() * getTarifaHora()) + recargoIngeniero;
    }

    @Override
    public String generarResumenEntrega() {
        return String.format(
                "[%s] Grabación en sesión: %s | Artista: %s | Sala: %s | Ing. residente: %s | Estado: %s | Costo estimado: $%.0f",
                getCodigo(),
                getTitulo(),
                getArtista() != null ? getArtista().getNombreArtistico() : "Sin artista",
                sala,
                ingenieroResidente ? "Sí" : "No",
                getEstado(),
                calcularCostoEstimado()
        );
    }
}
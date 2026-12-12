package cl.duoc.tomasestudio.tomasestudio.model;

import java.time.LocalDate;
import java.util.Set;

public class MezclaMaster extends ProyectoAudio {
    private static final Set<String> FORMATOS_VALIDOS = Set.of("WAV", "AIFF", "MP3");

    private int cantidadPistas;
    private String formatoSalida;

    public MezclaMaster() {
    }

    public MezclaMaster(int id, String codigo, String titulo, Artista artista,
                        EstadoProyecto estado, LocalDate fechaEntrega,
                        int horasEstimadas, double tarifaHora,
                        int cantidadPistas, String formatoSalida) {
        super(id, codigo, titulo, artista, estado, fechaEntrega, horasEstimadas, tarifaHora);
        setCantidadPistas(cantidadPistas);
        setFormatoSalida(formatoSalida);
    }

    public int getCantidadPistas() {
        return cantidadPistas;
    }

    public void setCantidadPistas(int cantidadPistas) {
        if (cantidadPistas < 1 || cantidadPistas > 200) {
            throw new IllegalArgumentException("La cantidad de pistas debe estar entre 1 y 200");
        }
        this.cantidadPistas = cantidadPistas;
    }

    public String getFormatoSalida() {
        return formatoSalida;
    }

    public void setFormatoSalida(String formatoSalida) {
        String normalizado = formatoSalida != null ? formatoSalida.trim().toUpperCase() : "";
        if (!FORMATOS_VALIDOS.contains(normalizado)) {
            throw new IllegalArgumentException("Formato de entrega no válido (WAV, AIFF o MP3)");
        }
        this.formatoSalida = normalizado;
    }

    @Override
    public double calcularCostoEstimado() {
        return (getHorasEstimadas() * getTarifaHora()) + (cantidadPistas * 500.0);
    }

    @Override
    public String generarResumenEntrega() {
        return String.format(
                "[%s] Mezcla/Master: %s | Artista: %s | Pistas: %d | Formato: %s | Estado: %s | Costo estimado: $%.0f",
                getCodigo(),
                getTitulo(),
                getArtista() != null ? getArtista().getNombreArtistico() : "Sin artista",
                cantidadPistas,
                formatoSalida,
                getEstado(),
                calcularCostoEstimado()
        );
    }
}
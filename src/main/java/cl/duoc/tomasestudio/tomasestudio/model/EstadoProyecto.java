package cl.duoc.tomasestudio.tomasestudio.model;

public enum EstadoProyecto {
    COTIZADO("Cotizado"),
    EN_PRODUCCION("En producción"),
    MEZCLANDO("Mezclando"),
    ENTREGADO("Entregado");

    private final String etiqueta;

    EstadoProyecto(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
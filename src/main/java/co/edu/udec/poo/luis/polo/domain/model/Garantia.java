package co.edu.udec.poo.luis.polo.domain.model;

import java.time.LocalDate;

public class Garantia {
    private String idGarantia;
    private LocalDate fechaInicio;
    private int duracionMeses;
    private String terminosCondiciones;

    public Garantia(String idGarantia, LocalDate fechaInicio, int duracionMeses, String terminosCondiciones) {
        this.idGarantia = idGarantia;
        this.fechaInicio = fechaInicio;
        this.duracionMeses = duracionMeses;
        this.terminosCondiciones = terminosCondiciones;
    }

    public boolean estaVigente(LocalDate fechaConsulta) {
        LocalDate fechaVencimiento = fechaInicio.plusMonths(duracionMeses);
        return !fechaConsulta.isAfter(fechaVencimiento);
    }

    public LocalDate getFechaVencimiento() {
        return fechaInicio.plusMonths(duracionMeses);
    }

    public String getIdGarantia() { return idGarantia; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public int getDuracionMeses() { return duracionMeses; }
    public String getTerminosCondiciones() { return terminosCondiciones; }

    @Override
    public String toString() {
        boolean vigente = estaVigente(LocalDate.now());
        return "[Garantía " + idGarantia + "] Duración: " + duracionMeses + " meses | Vence: " +
                getFechaVencimiento() + " | Estado: " + (vigente ? "VIGENTE" : "VENCIDA");
    }
}
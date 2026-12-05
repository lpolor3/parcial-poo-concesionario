package co.edu.udec.poo.luis.polo.domain.model;

import java.time.LocalDate;

public class CitaMnatenimiento {
    private String idCita;
    private LocalDate fechaProgramada;
    private String motivo;
    private boolean notificada;
    private Venta ventaVehiculo;

    public CitaMnatenimiento(String idCita, LocalDate fechaProgramada, String motivo, Venta ventaVehiculo) {
        this.idCita = idCita;
        this.fechaProgramada = fechaProgramada;
        this.motivo = motivo;
        this.ventaVehiculo = ventaVehiculo;
        this.notificada = false;
    }

    public String enviarNotificacionRecordatorio() {
        this.notificada = true;
        return "Notificación enviada a " + ventaVehiculo.getCliente().getNombre() +
                " (" + ventaVehiculo.getCliente().getEmail() + ") para cita el " + fechaProgramada;
    }

    public String getIdCita() { return idCita; }
    public LocalDate getFechaProgramada() { return fechaProgramada; }
    public String getMotivo() { return motivo; }
    public boolean isNotificada() { return notificada; }
    public Venta getVentaVehiculo() { return ventaVehiculo; }

    @Override
    public String toString() {
        return "[Cita " + idCita + "] Matrícula: " + ventaVehiculo.getMatriculaNuevo() +
                " | Fecha: " + fechaProgramada + " | Motivo: " + motivo +
                " | Notificada: " + (notificada ? "Sí" : "No");
    }
}
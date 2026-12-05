package co.edu.udec.poo.luis.polo.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Mantenimiento {
    private String idMantenimiento;
    private LocalDate fechaServicio;
    private String tipo; // PREVENTIVO o CORRECTIVO
    private String descripcionOperaciones;
    private double costoManoObra;
    private double otrosGastos;
    private Venta ventaVehiculo;
    private List<MovimientoPieza> piezasReemplazadas;

    public Mantenimiento(String idMantenimiento, LocalDate fechaServicio, String tipo,
                         String descripcionOperaciones, double costoManoObra, double otrosGastos, Venta ventaVehiculo) {
        this.idMantenimiento = idMantenimiento;
        this.fechaServicio = fechaServicio;
        this.tipo = tipo;
        this.descripcionOperaciones = descripcionOperaciones;
        this.costoManoObra = costoManoObra;
        this.otrosGastos = otrosGastos;
        this.ventaVehiculo = ventaVehiculo;
        this.piezasReemplazadas = new ArrayList<>();
    }

    public void registrarPiezaUtilizada(MovimientoPieza movimiento) {
        this.piezasReemplazadas.add(movimiento);
    }

    // Regla del caso: Si el vehículo está en garantía y la pieza aplica, no se cobra la pieza al cliente.
    public double calcularCostoTotalCliente() {
        double total = costoManoObra + otrosGastos;
        boolean vehiculoEnGarantia = ventaVehiculo.getGarantia() != null &&
                ventaVehiculo.getGarantia().estaVigente(fechaServicio);

        for (MovimientoPieza mov : piezasReemplazadas) {
            PiezaRepuesto p = mov.getPieza();
            if (!(vehiculoEnGarantia && p.isCubiertaPorGarantia())) {
                total += p.getPrecioVenta() * mov.getCantidad();
            }
        }
        return total;
    }

    public String getIdMantenimiento() { return idMantenimiento; }
    public LocalDate getFechaServicio() { return fechaServicio; }
    public String getTipo() { return tipo; }
    public String getDescripcionOperaciones() { return descripcionOperaciones; }
    public double getCostoManoObra() { return costoManoObra; }
    public double getOtrosGastos() { return otrosGastos; }
    public Venta getVentaVehiculo() { return ventaVehiculo; }
    public List<MovimientoPieza> getPiezasReemplazadas() { return piezasReemplazadas; }

    @Override
    public String toString() {
        return "[Mantenimiento " + idMantenimiento + "] Vehículo Matrícula: " + ventaVehiculo.getMatriculaNuevo() +
                " | Tipo: " + tipo + " | Fecha: " + fechaServicio +
                " | Operaciones: " + descripcionOperaciones +
                " | Costo a pagar cliente: $" + String.format("%,.2f", calcularCostoTotalCliente());
    }
}
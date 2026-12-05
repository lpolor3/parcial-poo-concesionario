package co.edu.udec.poo.luis.polo.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Venta {
    private String idVenta;
    private LocalDate fechaVenta;
    private String matriculaNuevo;
    private Cliente cliente;
    private Vendedor vendedor;
    private ModeloVehiculo modeloVendido;
    private List<ModeloOpcion> opcionesSeleccionadas;
    private VehiculoUsado vehiculoUsadoEntregado;
    private Garantia garantia;
    private Financiamiento financiamiento;

    public Venta(String idVenta, LocalDate fechaVenta, String matriculaNuevo, Cliente cliente,
                 Vendedor vendedor, ModeloVehiculo modeloVendido, VehiculoUsado vehiculoUsadoEntregado,
                 Garantia garantia, Financiamiento financiamiento) {
        this.idVenta = idVenta;
        this.fechaVenta = fechaVenta;
        this.matriculaNuevo = matriculaNuevo;
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.modeloVendido = modeloVendido;
        this.opcionesSeleccionadas = new ArrayList<>();
        this.vehiculoUsadoEntregado = vehiculoUsadoEntregado;
        this.garantia = garantia;
        this.financiamiento = financiamiento;
    }

    public void agregarOpcionSeleccionada(ModeloOpcion opcion) {
        this.opcionesSeleccionadas.add(opcion);
    }

    public double calcularPrecioFinal() {
        double total = modeloVendido.getPrecioBase();
        for (ModeloOpcion mo : opcionesSeleccionadas) {
            total += mo.getPrecioEnModelo();
        }
        if (vehiculoUsadoEntregado != null) {
            total -= vehiculoUsadoEntregado.getPrecioTasacion();
        }
        return Math.max(total, 0);
    }

    public String getIdVenta() { return idVenta; }
    public LocalDate getFechaVenta() { return fechaVenta; }
    public String getMatriculaNuevo() { return matriculaNuevo; }
    public Cliente getCliente() { return cliente; }
    public Vendedor getVendedor() { return vendedor; }
    public ModeloVehiculo getModeloVendido() { return modeloVendido; }
    public List<ModeloOpcion> getOpcionesSeleccionadas() { return opcionesSeleccionadas; }
    public VehiculoUsado getVehiculoUsadoEntregado() { return vehiculoUsadoEntregado; }
    public Garantia getGarantia() { return garantia; }
    public Financiamiento getFinanciamiento() { return financiamiento; }

    @Override
    public String toString() {
        return "[Venta " + idVenta + "] Fecha: " + fechaVenta + " | Matrícula Nuevo: " + matriculaNuevo +
                " | Vehículo: " + modeloVendido.getMarca() + " " + modeloVendido.getNombreModelo() +
                " | Cliente: " + cliente.getNombre() + " | Vendedor: " + vendedor.getNombre() +
                " | Opciones: " + opcionesSeleccionadas.size() +
                " | Total Neto: $" + String.format("%,.2f", calcularPrecioFinal());
    }
}
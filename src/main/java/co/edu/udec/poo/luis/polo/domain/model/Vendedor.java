package co.edu.udec.poo.luis.polo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Vendedor extends Persona {
    private String codigoVendedor;
    private boolean activo;
    private List<Venta> ventasRealizadas;

    public Vendedor(String dni, String nombre, String direccion, String telefono, String email, String codigoVendedor, boolean activo) {
        super(dni, nombre, direccion, telefono, email);
        this.codigoVendedor = codigoVendedor;
        this.activo = activo;
        this.ventasRealizadas = new ArrayList<>();
    }

    public void registrarVenta(Venta venta) {
        this.ventasRealizadas.add(venta);
    }

    public double calcularTotalVendido() {
        double total = 0;
        for (Venta v : ventasRealizadas) {
            total += v.calcularPrecioFinal();
        }
        return total;
    }

    public String getCodigoVendedor() { return codigoVendedor; }
    public void setCodigoVendedor(String codigoVendedor) { this.codigoVendedor = codigoVendedor; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public List<Venta> getVentasRealizadas() { return ventasRealizadas; }

    @Override
    public String toString() {
        return "[Vendedor " + codigoVendedor + "] " + obtenerInformacionBasica() +
                " | Estado: " + (activo ? "Activo" : "Inactivo") +
                " | Ventas: " + ventasRealizadas.size();
    }
}
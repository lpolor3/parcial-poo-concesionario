package co.edu.udec.poo.luis.polo.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona {
    private LocalDate fechaRegistro;
    private List<VehiculoUsado> vehiculosUsados;
    private List<Venta> comprasRealizadas;

    public Cliente(String dni, String nombre, String direccion, String telefono, String email, LocalDate fechaRegistro) {
        super(dni, nombre, direccion, telefono, email);
        this.fechaRegistro = fechaRegistro;
        this.vehiculosUsados = new ArrayList<>();
        this.comprasRealizadas = new ArrayList<>();
    }

    public void agregarVehiculoUsado(VehiculoUsado vehiculo) {
        this.vehiculosUsados.add(vehiculo);
    }

    public void agregarCompra(Venta venta) {
        this.comprasRealizadas.add(venta);
    }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public List<VehiculoUsado> getVehiculosUsados() { return vehiculosUsados; }
    public List<Venta> getComprasRealizadas() { return comprasRealizadas; }

    @Override
    public String toString() {
        return "[Cliente] " + obtenerInformacionBasica() + " | Registro: " + fechaRegistro +
                " | Compras: " + comprasRealizadas.size();
    }
}
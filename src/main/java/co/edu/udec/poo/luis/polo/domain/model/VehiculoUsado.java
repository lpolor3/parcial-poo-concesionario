package co.edu.udec.poo.luis.polo.domain.model;

import java.time.LocalDate;

public class VehiculoUsado {
    private String matricula;
    private String marca;
    private String modelo;
    private double precioTasacion;
    private LocalDate fechaEntrega;
    private Cliente clientePropietario;

    public VehiculoUsado(String matricula, String marca, String modelo, double precioTasacion, LocalDate fechaEntrega, Cliente clientePropietario) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.precioTasacion = precioTasacion;
        this.fechaEntrega = fechaEntrega;
        this.clientePropietario = clientePropietario;
    }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getPrecioTasacion() { return precioTasacion; }
    public void setPrecioTasacion(double precioTasacion) { this.precioTasacion = precioTasacion; }

    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public Cliente getClientePropietario() { return clientePropietario; }
    public void setClientePropietario(Cliente clientePropietario) { this.clientePropietario = clientePropietario; }

    @Override
    public String toString() {
        return "[Usado Matrícula: " + matricula + "] " + marca + " " + modelo +
                " | Tasación: $" + String.format("%,.2f", precioTasacion) +
                " | Entregado el: " + fechaEntrega + " por " + clientePropietario.getNombre();
    }
}
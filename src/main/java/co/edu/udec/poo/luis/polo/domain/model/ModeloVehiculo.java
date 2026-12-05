package co.edu.udec.poo.luis.polo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class ModeloVehiculo {
    private String idModelo;
    private String marca;
    private String nombreModelo;
    private int cilindrada;
    private double precioBase;
    private List<ModeloOpcion> opcionesDisponibles;

    public ModeloVehiculo(String idModelo, String marca, String nombreModelo, int cilindrada, double precioBase) {
        this.idModelo = idModelo;
        this.marca = marca;
        this.nombreModelo = nombreModelo;
        this.cilindrada = cilindrada;
        this.precioBase = precioBase;
        this.opcionesDisponibles = new ArrayList<>();
    }

    public void agregarOpcionDisponible(OpcionAdicional opcion, double precioEnEsteModelo) {
        ModeloOpcion mo = new ModeloOpcion(this, opcion, precioEnEsteModelo);
        this.opcionesDisponibles.add(mo);
    }

    public String getIdModelo() { return idModelo; }
    public void setIdModelo(String idModelo) { this.idModelo = idModelo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getNombreModelo() { return nombreModelo; }
    public void setNombreModelo(String nombreModelo) { this.nombreModelo = nombreModelo; }

    public int getCilindrada() { return cilindrada; }
    public void setCilindrada(int cilindrada) { this.cilindrada = cilindrada; }

    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }

    public List<ModeloOpcion> getOpcionesDisponibles() { return opcionesDisponibles; }

    @Override
    public String toString() {
        return "[Modelo " + idModelo + "] " + marca + " " + nombreModelo +
                " (" + cilindrada + "cc) | Precio Base: $" + String.format("%,.2f", precioBase);
    }
}
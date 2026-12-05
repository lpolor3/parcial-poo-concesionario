package co.edu.udec.poo.luis.polo.domain.model;

public class PiezaRepuesto {
    private String idPieza;
    private String nombre;
    private String marca;
    private String modeloCompatible;
    private double precioCompra;
    private double precioVenta;
    private String tipo; // ORIGINAL o GENERICA
    private int unidadesExistencia;
    private boolean cubiertaPorGarantia;
    private String descripcion;

    public PiezaRepuesto(String idPieza, String nombre, String marca, String modeloCompatible,
                         double precioCompra, double precioVenta, String tipo,
                         int unidadesExistencia, boolean cubiertaPorGarantia, String descripcion) {
        this.idPieza = idPieza;
        this.nombre = nombre;
        this.marca = marca;
        this.modeloCompatible = modeloCompatible;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.tipo = tipo;
        this.unidadesExistencia = unidadesExistencia;
        this.cubiertaPorGarantia = cubiertaPorGarantia;
        this.descripcion = descripcion;
    }

    public void incrementarStock(int cantidad) {
        this.unidadesExistencia += cantidad;
    }

    public boolean descontarStock(int cantidad) {
        if (this.unidadesExistencia >= cantidad) {
            this.unidadesExistencia -= cantidad;
            return true;
        }
        return false;
    }

    public String getIdPieza() { return idPieza; }
    public String getNombre() { return nombre; }
    public String getMarca() { return marca; }
    public String getModeloCompatible() { return modeloCompatible; }
    public double getPrecioCompra() { return precioCompra; }
    public double getPrecioVenta() { return precioVenta; }
    public String getTipo() { return tipo; }
    public int getUnidadesExistencia() { return unidadesExistencia; }
    public boolean isCubiertaPorGarantia() { return cubiertaPorGarantia; }
    public String getDescripcion() { return descripcion; }

    @Override
    public String toString() {
        return "[Pieza " + idPieza + "] " + nombre + " (" + tipo + ") | Stock: " + unidadesExistencia +
                " | Venta: $" + String.format("%,.2f", precioVenta) +
                " | Cubre Garantía: " + (cubiertaPorGarantia ? "Sí" : "No");
    }
}
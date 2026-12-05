package co.edu.udec.poo.luis.polo.domain.model;

public class ModeloOpcion {
    private ModeloVehiculo modelo;
    private OpcionAdicional opcion;
    private double precioEnModelo;

    public ModeloOpcion(ModeloVehiculo modelo, OpcionAdicional opcion, double precioEnModelo) {
        this.modelo = modelo;
        this.opcion = opcion;
        this.precioEnModelo = precioEnModelo;
    }

    public ModeloVehiculo getModelo() { return modelo; }
    public void setModelo(ModeloVehiculo modelo) { this.modelo = modelo; }

    public OpcionAdicional getOpcion() { return opcion; }
    public void setOpcion(OpcionAdicional opcion) { this.opcion = opcion; }

    public double getPrecioEnModelo() { return precioEnModelo; }
    public void setPrecioEnModelo(double precioEnModelo) { this.precioEnModelo = precioEnModelo; }

    @Override
    public String toString() {
        return opcion.getNombre() + " para " + modelo.getMarca() + " " + modelo.getNombreModelo() +
                " -> Precio: $" + String.format("%,.2f", precioEnModelo);
    }
}
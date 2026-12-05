package co.edu.udec.poo.luis.polo.domain.model;

public class OpcionAdicional {
    private String idOpcion;
    private String nombre;
    private String descripcion;

    public OpcionAdicional(String idOpcion, String nombre, String descripcion) {
        this.idOpcion = idOpcion;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getIdOpcion() { return idOpcion; }
    public void setIdOpcion(String idOpcion) { this.idOpcion = idOpcion; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return "[Opción " + idOpcion + "] " + nombre + " - " + descripcion;
    }
}
package co.edu.udec.poo.luis.polo.domain.model;

import java.time.LocalDate;

public class MovimientoPieza {
    private String idMovimiento;
    private String tipoMovimiento; // ENTRADA o SALIDA
    private int cantidad;
    private LocalDate fecha;
    private String funcionarioAlmacen;
    private PiezaRepuesto pieza;
    private Mantenimiento mantenimientoAsociado; // null si es ENTRADA por compra a proveedor

    public MovimientoPieza(String idMovimiento, String tipoMovimiento, int cantidad, LocalDate fecha,
                           String funcionarioAlmacen, PiezaRepuesto pieza, Mantenimiento mantenimientoAsociado) {
        this.idMovimiento = idMovimiento;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.funcionarioAlmacen = funcionarioAlmacen;
        this.pieza = pieza;
        this.mantenimientoAsociado = mantenimientoAsociado;
    }

    public String getIdMovimiento() { return idMovimiento; }
    public String getTipoMovimiento() { return tipoMovimiento; }
    public int getCantidad() { return cantidad; }
    public LocalDate getFecha() { return fecha; }
    public String getFuncionarioAlmacen() { return funcionarioAlmacen; }
    public PiezaRepuesto getPieza() { return pieza; }
    public Mantenimiento getMantenimientoAsociado() { return mantenimientoAsociado; }

    @Override
    public String toString() {
        String detalleMant = (mantenimientoAsociado != null) ? " | Mant: " + mantenimientoAsociado.getIdMantenimiento() : " | Abastecimiento Almacén";
        return "[Mov " + idMovimiento + "] " + tipoMovimiento + " x" + cantidad + " de " + pieza.getNombre() +
                " | Fecha: " + fecha + " | Funcionario: " + funcionarioAlmacen + detalleMant;
    }
}
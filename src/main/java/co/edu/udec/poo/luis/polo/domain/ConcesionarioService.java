package co.edu.udec.poo.luis.polo.domain;

import co.edu.udec.poo.luis.polo.domain.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ConcesionarioService {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Vendedor> vendedores = new ArrayList<>();
    private List<ModeloVehiculo> modelos = new ArrayList<>();
    private List<OpcionAdicional> opciones = new ArrayList<>();
    private List<VehiculoUsado> vehiculosUsados = new ArrayList<>();
    private List<Venta> ventas = new ArrayList<>();
    private List<PiezaRepuesto> inventarioPiezas = new ArrayList<>();
    private List<MovimientoPieza> movimientosPiezas = new ArrayList<>();
    private List<Mantenimiento> mantenimientos = new ArrayList<>();
    private List<CitaMnatenimiento> citas = new ArrayList<>();

    public ConcesionarioService() {
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        // 1. Clientes y Vendedores
        Cliente c1 = new Cliente("1047456123", "Carlos Mendoza", "Bocagrande Cra 2", "3001112233", "carlos@mail.com", LocalDate.now().minusMonths(4));
        Cliente c2 = new Cliente("1143222987", "María Fernanda Gómez", "Manga Calle Real", "3104445566", "mafe@mail.com", LocalDate.now().minusMonths(1));
        clientes.add(c1);
        clientes.add(c2);

        Vendedor v1 = new Vendedor("73123456", "Andrés Felipe Torres", "Centro Histórico", "3207778899", "atorres@concesionario.com", "V-01", true);
        vendedores.add(v1);

        // 2. Opciones y Modelos
        OpcionAdicional op1 = new OpcionAdicional("OP-01", "Aire Acondicionado Dual", "Climatizador automático bizona");
        OpcionAdicional op2 = new OpcionAdicional("OP-02", "Pintura Metalizada", "Acabado tricapa resistente UV");
        opciones.add(op1);
        opciones.add(op2);

        ModeloVehiculo m1 = new ModeloVehiculo("MOD-01", "Toyota", "Corolla Cross", 2000, 125000000);
        m1.agregarOpcionDisponible(op1, 3500000);
        m1.agregarOpcionDisponible(op2, 2200000);

        ModeloVehiculo m2 = new ModeloVehiculo("MOD-02", "Mazda", "CX-30", 2500, 132000000);
        m2.agregarOpcionDisponible(op1, 4000000);
        m2.agregarOpcionDisponible(op2, 2500000);

        modelos.add(m1);
        modelos.add(m2);

        // 3. Vehículo usado entregado como parte de pago
        VehiculoUsado usado1 = new VehiculoUsado("KLM-456", "Renault", "Logan", 32000000, LocalDate.now().minusMonths(3), c1);
        c1.agregarVehiculoUsado(usado1);
        vehiculosUsados.add(usado1);

        // 4. Venta con Garantía y Financiamiento
        Garantia g1 = new Garantia("GAR-01", LocalDate.now().minusMonths(3), 24, "Cobertura tren motriz y electrónica");
        Financiamiento f1 = new Financiamiento("FIN-01", 60000000, 14.5, 48);
        Venta venta1 = new Venta("VEN-01", LocalDate.now().minusMonths(3), "NXY-901", c1, v1, m1, usado1, g1, f1);
        venta1.agregarOpcionSeleccionada(m1.getOpcionesDisponibles().get(0));
        c1.agregarCompra(venta1);
        v1.registrarVenta(venta1);
        ventas.add(venta1);

        // 5. Piezas en almacén y Movimiento de entrada
        PiezaRepuesto p1 = new PiezaRepuesto("PZA-01", "Filtro de Aceite Sintético", "Toyota", "Corolla Cross", 45000, 85000, "ORIGINAL", 20, true, "Filtro OEM");
        PiezaRepuesto p2 = new PiezaRepuesto("PZA-02", "Pastillas de Freno Delanteras", "Brembo", "Universal", 180000, 310000, "GENERICA", 12, false, "Juego pastillas cerámicas");
        inventarioPiezas.add(p1);
        inventarioPiezas.add(p2);

        movimientosPiezas.add(new MovimientoPieza("MOV-01", "ENTRADA", 20, LocalDate.now().minusMonths(2), "Jorge Almacenista", p1, null));

        // 6. Mantenimiento con reemplazo de pieza en garantía
        Mantenimiento mant1 = new Mantenimiento("MANT-01", LocalDate.now().minusDays(10), "PREVENTIVO", "Cambio de aceite 5.000 km", 120000, 15000, venta1);
        p1.descontarStock(1);
        MovimientoPieza salida1 = new MovimientoPieza("MOV-02", "SALIDA", 1, LocalDate.now().minusDays(10), "Jorge Almacenista", p1, mant1);
        movimientosPiezas.add(salida1);
        mant1.registrarPiezaUtilizada(salida1);
        mantenimientos.add(mant1);

        // 7. Cita programada
        CitaMnatenimiento cita1 = new CitaMnatenimiento("CITA-01", LocalDate.now().plusDays(15), "Revisión preventiva 10.000 km", venta1);
        cita1.enviarNotificacionRecordatorio();
        citas.add(cita1);
    }

    // Métodos de registro y consulta
    public void registrarCliente(Cliente c) { clientes.add(c); }
    public List<Cliente> getClientes() { return clientes; }

    public void registrarVendedor(Vendedor v) { vendedores.add(v); }
    public List<Vendedor> getVendedores() { return vendedores; }

    public void registrarModelo(ModeloVehiculo m) { modelos.add(m); }
    public List<ModeloVehiculo> getModelos() { return modelos; }

    public void registrarOpcion(OpcionAdicional o) { opciones.add(o); }
    public List<OpcionAdicional> getOpciones() { return opciones; }

    public void registrarVehiculoUsado(VehiculoUsado vu) {
        vu.getClientePropietario().agregarVehiculoUsado(vu);
        vehiculosUsados.add(vu);
    }
    public List<VehiculoUsado> getVehiculosUsados() { return vehiculosUsados; }

    public void registrarVenta(Venta v) {
        v.getCliente().agregarCompra(v);
        v.getVendedor().registrarVenta(v);
        ventas.add(v);
    }
    public List<Venta> getVentas() { return ventas; }

    public void registrarPieza(PiezaRepuesto p, String funcionario) {
        inventarioPiezas.add(p);
        movimientosPiezas.add(new MovimientoPieza("MOV-" + (movimientosPiezas.size() + 1),
                "ENTRADA", p.getUnidadesExistencia(), LocalDate.now(), funcionario, p, null));
    }
    public List<PiezaRepuesto> getInventarioPiezas() { return inventarioPiezas; }
    public List<MovimientoPieza> getMovimientosPiezas() { return movimientosPiezas; }

    public void registrarMantenimiento(Mantenimiento m) { mantenimientos.add(m); }
    public List<Mantenimiento> getMantenimientos() { return mantenimientos; }

    public void registrarCita(CitaMnatenimiento c) { citas.add(c); }
    public List<CitaMnatenimiento> getCitas() { return citas; }
}
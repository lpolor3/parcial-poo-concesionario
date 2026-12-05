package co.edu.udec.poo.luis.polo.ui;

import co.edu.udec.poo.luis.polo.domain.ConcesionarioService;
import co.edu.udec.poo.luis.polo.domain.model.*;
import java.time.LocalDate;
import java.util.Scanner;

public class MenuConsola {
    private final ConcesionarioService service;
    private final Scanner scanner;

    public MenuConsola() {
        this.service = new ConcesionarioService();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion = -1;
        while (opcion != 0) {
            mostrarMenuPrincipal();
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                procesarOpcion(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingresa un número válido.");
            }
        }
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n=======================================================");
        System.out.println("  SISTEMA DE GESTIÓN DE CONCESIONARIO DE AUTOMÓVILES");
        System.out.println("=======================================================");
        System.out.println("1.  Crear Cliente             | 2.  Consultar Clientes");
        System.out.println("3.  Crear Vendedor            | 4.  Consultar Vendedores");
        System.out.println("5.  Crear Modelo Vehículo     | 6.  Consultar Modelos y Opciones");
        System.out.println("7.  Crear Opción Adicional    | 8.  Asociar Opción a Modelo");
        System.out.println("9.  Registrar Vehículo Usado  | 10. Consultar Vehículos Usados");
        System.out.println("11. Registrar Venta           | 12. Consultar Ventas, Garantías y Finanzas");
        System.out.println("13. Crear Pieza Repuesto      | 14. Consultar Inventario y Movimientos");
        System.out.println("15. Registrar Mantenimiento   | 16. Consultar Mantenimientos");
        System.out.println("17. Programar Cita Servicio   | 18. Consultar Citas y Notificar");
        System.out.println("0.  Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> crearCliente();
            case 2 -> service.getClientes().forEach(System.out::println);
            case 3 -> crearVendedor();
            case 4 -> service.getVendedores().forEach(System.out::println);
            case 5 -> crearModelo();
            case 6 -> consultarModelos();
            case 7 -> crearOpcionAdicional();
            case 8 -> asociarOpcionAModelo();
            case 9 -> registrarVehiculoUsado();
            case 10 -> service.getVehiculosUsados().forEach(System.out::println);
            case 11 -> registrarVenta();
            case 12 -> consultarVentasCompletas();
            case 13 -> crearPieza();
            case 14 -> consultarInventario();
            case 15 -> registrarMantenimiento();
            case 16 -> service.getMantenimientos().forEach(System.out::println);
            case 17 -> programarCita();
            case 18 -> consultarCitas();
            case 0 -> System.out.println("Saliendo del sistema...");
            default -> System.out.println("Opción no válida.");
        }
    }

    private void crearCliente() {
        System.out.print("DNI: "); String dni = scanner.nextLine();
        System.out.print("Nombre: "); String nombre = scanner.nextLine();
        System.out.print("Dirección: "); String dir = scanner.nextLine();
        System.out.print("Teléfono: "); String tel = scanner.nextLine();
        System.out.print("Email: "); String email = scanner.nextLine();
        service.registrarCliente(new Cliente(dni, nombre, dir, tel, email, LocalDate.now()));
        System.out.println("Cliente registrado exitosamente.");
    }

    private void crearVendedor() {
        System.out.print("DNI: "); String dni = scanner.nextLine();
        System.out.print("Nombre: "); String nombre = scanner.nextLine();
        System.out.print("Dirección: "); String dir = scanner.nextLine();
        System.out.print("Teléfono: "); String tel = scanner.nextLine();
        System.out.print("Email: "); String email = scanner.nextLine();
        System.out.print("Código Vendedor (ej. V-02): "); String cod = scanner.nextLine();
        service.registrarVendedor(new Vendedor(dni, nombre, dir, tel, email, cod, true));
        System.out.println("Vendedor registrado exitosamente.");
    }

    private void crearModelo() {
        System.out.print("ID Modelo (ej. MOD-03): "); String id = scanner.nextLine();
        System.out.print("Marca: "); String marca = scanner.nextLine();
        System.out.print("Nombre Modelo: "); String nom = scanner.nextLine();
        System.out.print("Cilindrada (cc): "); int cil = Integer.parseInt(scanner.nextLine());
        System.out.print("Precio Base: "); double precio = Double.parseDouble(scanner.nextLine());
        service.registrarModelo(new ModeloVehiculo(id, marca, nom, cil, precio));
        System.out.println("Modelo registrado exitosamente.");
    }

    private void consultarModelos() {
        for (ModeloVehiculo m : service.getModelos()) {
            System.out.println(m);
            for (ModeloOpcion mo : m.getOpcionesDisponibles()) {
                System.out.println("   -> " + mo);
            }
        }
    }

    private void crearOpcionAdicional() {
        System.out.print("ID Opción (ej. OP-03): "); String id = scanner.nextLine();
        System.out.print("Nombre: "); String nom = scanner.nextLine();
        System.out.print("Descripción: "); String desc = scanner.nextLine();
        service.registrarOpcion(new OpcionAdicional(id, nom, desc));
        System.out.println("Opción adicional creada.");
    }

    private void asociarOpcionAModelo() {
        System.out.println("Seleccione índice de Modelo:");
        for (int i = 0; i < service.getModelos().size(); i++)
            System.out.println(i + ". " + service.getModelos().get(i));
        int idxM = Integer.parseInt(scanner.nextLine());

        System.out.println("Seleccione índice de Opción:");
        for (int i = 0; i < service.getOpciones().size(); i++)
            System.out.println(i + ". " + service.getOpciones().get(i));
        int idxO = Integer.parseInt(scanner.nextLine());

        System.out.print("Precio específico de esta opción para este modelo: ");
        double precio = Double.parseDouble(scanner.nextLine());

        service.getModelos().get(idxM).agregarOpcionDisponible(service.getOpciones().get(idxO), precio);
        System.out.println("Opción asociada al modelo con su precio específico.");
    }

    private void registrarVehiculoUsado() {
        System.out.println("Seleccione índice de Cliente propietario:");
        for (int i = 0; i < service.getClientes().size(); i++)
            System.out.println(i + ". " + service.getClientes().get(i));
        Cliente c = service.getClientes().get(Integer.parseInt(scanner.nextLine()));

        System.out.print("Matrícula usado: "); String mat = scanner.nextLine();
        System.out.print("Marca: "); String marca = scanner.nextLine();
        System.out.print("Modelo: "); String mod = scanner.nextLine();
        System.out.print("Precio tasación: "); double tas = Double.parseDouble(scanner.nextLine());

        service.registrarVehiculoUsado(new VehiculoUsado(mat, marca, mod, tas, LocalDate.now(), c));
        System.out.println("Vehículo usado registrado.");
    }

    private void registrarVenta() {
        System.out.print("ID Venta (ej. VEN-02): "); String idVenta = scanner.nextLine();
        System.out.print("Matrícula vehículo nuevo: "); String mat = scanner.nextLine();

        System.out.println("Seleccione Cliente:");
        for (int i = 0; i < service.getClientes().size(); i++)
            System.out.println(i + ". " + service.getClientes().get(i));
        Cliente c = service.getClientes().get(Integer.parseInt(scanner.nextLine()));

        System.out.println("Seleccione Vendedor:");
        for (int i = 0; i < service.getVendedores().size(); i++)
            System.out.println(i + ". " + service.getVendedores().get(i));
        Vendedor v = service.getVendedores().get(Integer.parseInt(scanner.nextLine()));

        System.out.println("Seleccione Modelo:");
        for (int i = 0; i < service.getModelos().size(); i++)
            System.out.println(i + ". " + service.getModelos().get(i));
        ModeloVehiculo m = service.getModelos().get(Integer.parseInt(scanner.nextLine()));

        VehiculoUsado usado = null;
        if (!c.getVehiculosUsados().isEmpty()) {
            System.out.print("¿Entrega vehículo usado en parte de pago? (S/N): ");
            if (scanner.nextLine().equalsIgnoreCase("S")) {
                usado = c.getVehiculosUsados().get(0);
            }
        }

        System.out.print("Duración garantía (meses): ");
        int mesesGarantia = Integer.parseInt(scanner.nextLine());
        Garantia gar = new Garantia("GAR-" + idVenta, LocalDate.now(), mesesGarantia, "Garantía estándar concesionario");

        Financiamiento fin = null;
        System.out.print("¿Requiere financiamiento? (S/N): ");
        if (scanner.nextLine().equalsIgnoreCase("S")) {
            System.out.print("Monto a financiar: "); double monto = Double.parseDouble(scanner.nextLine());
            System.out.print("Tasa anual (%): "); double tasa = Double.parseDouble(scanner.nextLine());
            System.out.print("Número de cuotas: "); int cuotas = Integer.parseInt(scanner.nextLine());
            fin = new Financiamiento("FIN-" + idVenta, monto, tasa, cuotas);
        }

        Venta venta = new Venta(idVenta, LocalDate.now(), mat, c, v, m, usado, gar, fin);
        if (!m.getOpcionesDisponibles().isEmpty()) {
            System.out.print("¿Agregar primera opción disponible del modelo? (S/N): ");
            if (scanner.nextLine().equalsIgnoreCase("S")) {
                venta.agregarOpcionSeleccionada(m.getOpcionesDisponibles().get(0));
            }
        }

        service.registrarVenta(venta);
        System.out.println("Venta registrada: " + venta);
    }

    private void consultarVentasCompletas() {
        for (Venta v : service.getVentas()) {
            System.out.println(v);
            if (v.getGarantia() != null) System.out.println("   " + v.getGarantia());
            if (v.getFinanciamiento() != null) System.out.println("   " + v.getFinanciamiento());
            if (v.getVehiculoUsadoEntregado() != null) System.out.println("   Entregado: " + v.getVehiculoUsadoEntregado());
        }
    }

    private void crearPieza() {
        System.out.print("ID Pieza: "); String id = scanner.nextLine();
        System.out.print("Nombre: "); String nom = scanner.nextLine();
        System.out.print("Marca: "); String marca = scanner.nextLine();
        System.out.print("Modelo compatible: "); String mod = scanner.nextLine();
        System.out.print("Precio compra: "); double pc = Double.parseDouble(scanner.nextLine());
        System.out.print("Precio venta: "); double pv = Double.parseDouble(scanner.nextLine());
        System.out.print("Tipo (ORIGINAL/GENERICA): "); String tipo = scanner.nextLine().toUpperCase();
        System.out.print("Unidades iniciales: "); int stock = Integer.parseInt(scanner.nextLine());
        System.out.print("¿Cubre garantía? (true/false): "); boolean gar = Boolean.parseBoolean(scanner.nextLine());
        System.out.print("Descripción: "); String desc = scanner.nextLine();
        System.out.print("Funcionario de almacén que recibe: "); String func = scanner.nextLine();

        service.registrarPieza(new PiezaRepuesto(id, nom, marca, mod, pc, pv, tipo, stock, gar, desc), func);
        System.out.println("Pieza agregada al inventario y movimiento de ENTRADA registrado.");
    }

    private void consultarInventario() {
        System.out.println("--- PIEZAS EN ALMACÉN ---");
        service.getInventarioPiezas().forEach(System.out::println);
        System.out.println("--- MOVIMIENTOS DE ALMACÉN (ENTRADAS/SALIDAS) ---");
        service.getMovimientosPiezas().forEach(System.out::println);
    }

    private void registrarMantenimiento() {
        System.out.println("Seleccione Venta / Vehículo:");
        for (int i = 0; i < service.getVentas().size(); i++)
            System.out.println(i + ". " + service.getVentas().get(i));
        Venta v = service.getVentas().get(Integer.parseInt(scanner.nextLine()));

        System.out.print("ID Mantenimiento: "); String id = scanner.nextLine();
        System.out.print("Tipo (PREVENTIVO/CORRECTIVO): "); String tipo = scanner.nextLine().toUpperCase();
        System.out.print("Descripción operaciones: "); String desc = scanner.nextLine();
        System.out.print("Costo mano de obra: "); double mo = Double.parseDouble(scanner.nextLine());
        System.out.print("Otros gastos: "); double og = Double.parseDouble(scanner.nextLine());

        Mantenimiento mant = new Mantenimiento(id, LocalDate.now(), tipo, desc, mo, og, v);

        System.out.print("¿Se reemplazó una pieza del almacén? (S/N): ");
        if (scanner.nextLine().equalsIgnoreCase("S")) {
            for (int i = 0; i < service.getInventarioPiezas().size(); i++)
                System.out.println(i + ". " + service.getInventarioPiezas().get(i));
            PiezaRepuesto pieza = service.getInventarioPiezas().get(Integer.parseInt(scanner.nextLine()));
            System.out.print("Cantidad utilizada: "); int cant = Integer.parseInt(scanner.nextLine());
            System.out.print("Funcionario almacén que entrega: "); String func = scanner.nextLine();

            if (pieza.descontarStock(cant)) {
                MovimientoPieza mov = new MovimientoPieza("MOV-" + (service.getMovimientosPiezas().size() + 1),
                        "SALIDA", cant, LocalDate.now(), func, pieza, mant);
                service.getMovimientosPiezas().add(mov);
                mant.registrarPiezaUtilizada(mov);
            } else {
                System.out.println("Stock insuficiente.");
            }
        }

        service.registrarMantenimiento(mant);
        System.out.println("Mantenimiento registrado: " + mant);
    }

    private void programarCita() {
        System.out.println("Seleccione Venta / Vehículo:");
        for (int i = 0; i < service.getVentas().size(); i++)
            System.out.println(i + ". " + service.getVentas().get(i));
        Venta v = service.getVentas().get(Integer.parseInt(scanner.nextLine()));

        System.out.print("ID Cita: "); String id = scanner.nextLine();
        System.out.print("Días a partir de hoy para la cita: "); int dias = Integer.parseInt(scanner.nextLine());
        System.out.print("Motivo: "); String motivo = scanner.nextLine();

        CitaMnatenimiento cita = new CitaMnatenimiento(id, LocalDate.now().plusDays(dias), motivo, v);
        System.out.println("Recordatorio: " + cita.enviarNotificacionRecordatorio());
        service.registrarCita(cita);
    }

    private void consultarCitas() {
        service.getCitas().forEach(System.out::println);
    }
}
package tienda;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import tienda.conexion.ConexionBD;
import tienda.dao.TiendaDAO;
import tienda.dao.VideojuegoDAO;
import tienda.dao.ClienteDAO;
import tienda.dao.CompraDAO;
import tienda.dao.EmpleadoDAO;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        // Probar conexion con MySQL
        Connection conexion = ConexionBD.conectar();

        if (conexion != null) {
            System.out.println("La base de datos esta conectada.");

            try {
                conexion.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      TIENDA DE VIDEOJUEGOS");
        System.out.println("=================================");

        int opcionMenu = 3;
        while (opcionMenu != 4) {
            // SELECCIONAR O CREAR TIENDA
            System.out.println("\n--- SELECCIONAR TIENDA ---");

            TiendaDAO tiendaDAO = new TiendaDAO();
            VideojuegoDAO videojuegoDAO = new VideojuegoDAO();
            ClienteDAO clienteDAO = new ClienteDAO();
            EmpleadoDAO empleadoDAO = new EmpleadoDAO();
            CompraDAO compraDAO = new CompraDAO();

            Tienda tienda;
            int idTienda;

            try {

                ArrayList<Tienda> tiendas = tiendaDAO.listar();

                int opcion = 0;

                if (tiendas.isEmpty()) {

                    System.out.println("No hay tiendas registradas.");
                    System.out.println("Debe crear una nueva tienda.");

                } else {

                    System.out.println("Tiendas disponibles:");

                    for (int i = 0; i < tiendas.size(); i++) {

                        System.out.println(
                        (i + 1) + ". " + tiendas.get(i).getNombre()
                        );
                    }

                    System.out.println("0. Crear nueva tienda");

                    do {

                        opcion = leerEntero(scanner, "Seleccione una opción: ");

                        if (opcion < 0 || opcion > tiendas.size()) {
                            System.out.println("Opción inválida.");
                        }

                    } while (opcion < 0 || opcion > tiendas.size());
                }

                if (opcion == 0) {

                    String nombreTienda = leerTexto(
                    scanner,
                    "Ingrese el nombre de la tienda: "
                    );

                    tienda = new Tienda(nombreTienda);

                    idTienda = tiendaDAO.insertar(tienda);

                    System.out.println("Tienda creada correctamente.");

                } else {

                    tienda = tiendas.get(opcion - 1);

                    idTienda = tienda.getIdTienda();

                    System.out.println("Tienda seleccionada correctamente.");
                }

                System.out.println("Nombre: " + tienda.getNombre());
                System.out.println("ID de la tienda: " + idTienda);

            } catch (SQLException e) {

                System.out.println("Error al seleccionar la tienda.");
                System.out.println(e.getMessage());

                scanner.close();
                return;
            }


            // PRUEBA DE LAS OPERACIONES CRUD
            System.out.println("\n¿Desea realizar la prueba CRUD?");
            System.out.println("1. Sí");
            System.out.println("2. No");

            if (leerOpcion(scanner, 1, 2) == 1) {
                System.out.println("\n--- PRUEBA CRUD ---");

                try {

                    // CREATE
                    String nombrePrueba = "PRUEBA CRUD " + System.currentTimeMillis();

                    Videojuego prueba = new Videojuego(
                    nombrePrueba,
                    1000,
                    "Prueba",
                    1
                    );

                    boolean creado = videojuegoDAO.insertar(prueba, idTienda);

                    if (creado) {
                        System.out.println("CREATE: videojuego insertado correctamente.");
                    }

                    // READ
                    ArrayList<Videojuego> listaPrueba = videojuegoDAO.listar(idTienda);

                    Videojuego encontrado = null;

                    for (Videojuego videojuego : listaPrueba) {

                        if (videojuego.getNombre().equals(nombrePrueba)) {
                            encontrado = videojuego;
                            break;
                        }
                    }

                    if (encontrado != null) {

                        System.out.println("READ: videojuego encontrado correctamente.");

                        // UPDATE
                        encontrado.setStock(5);

                        boolean actualizado = videojuegoDAO.actualizar(
                        encontrado.getIdVideojuego(),
                        encontrado
                        );

                        if (actualizado) {
                            System.out.println("UPDATE: stock actualizado correctamente.");
                        }

                        // DELETE
                        boolean eliminado = videojuegoDAO.eliminar(
                        encontrado.getIdVideojuego()
                        );

                        if (eliminado) {
                            System.out.println("DELETE: videojuego eliminado correctamente.");
                        }

                    } else {
                        System.out.println("No se encontró el videojuego de prueba.");
                    }

                } catch (SQLException e) {

                    System.out.println("Error durante la prueba CRUD: " + e.getMessage());
                }

            }

            do {
                // SELECCIONAR O CREAR CLIENTE
                System.out.println("\n--- CLIENTES ---");
                Cliente cliente;

                try {
                    ArrayList<Cliente> clientes = clienteDAO.listar();
                    int opcionCliente = 0;

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados. Debe registrar uno.");
                    } else {
                        for (int i = 0; i < clientes.size(); i++) {
                            Cliente c = clientes.get(i);
                            System.out.println((i + 1) + ". " + c.getNombre()
                            + " | DNI: " + c.getDni() + " | Saldo: $" + c.getDinero());
                        }
                        System.out.println("0. Registrar nuevo cliente");
                        opcionCliente = leerOpcion(scanner, 0, clientes.size());
                    }

                    if (opcionCliente == 0) {
                        String nombreCliente = leerTexto(scanner, "Ingrese nombre del cliente: ");
                        int dniCliente = leerDNI(scanner, "Ingrese DNI del cliente: ");
                        double dineroCliente = leerDoubleMinimo(scanner, "Ingrese dinero del cliente: ", 0);
                        cliente = new Cliente(nombreCliente, dniCliente, dineroCliente);

                        if (!clienteDAO.insertar(cliente)) {
                            throw new SQLException("No se pudo guardar el cliente.");
                        }
                        System.out.println("Cliente registrado correctamente.");
                    } else {
                        cliente = clientes.get(opcionCliente - 1);
                        System.out.println("Cliente seleccionado correctamente.");
                    }
                    tienda.agregarPersona(cliente);
                    System.out.println("Nombre: " + cliente.getNombre());
                    System.out.println("Saldo disponible: $" + cliente.getDinero());
                } catch (SQLException e) {
                    System.out.println("Error al seleccionar el cliente: " + e.getMessage());
                    scanner.close();
                    return;
                }

                // SELECCIONAR O CREAR EMPLEADO
                System.out.println("\n--- EMPLEADOS ---");

                Empleado empleado;

                try {

                    ArrayList<Empleado> empleados = empleadoDAO.listar(idTienda);

                    int opcionEmpleado = 0;

                    if (empleados.isEmpty()) {

                        System.out.println("No hay empleados registrados en esta tienda.");

                    } else {

                        for (int i = 0; i < empleados.size(); i++) {

                            Empleado e = empleados.get(i);

                            System.out.println(
                            (i + 1) + ". " + e.getNombre()
                            + " | DNI: " + e.getDni()
                            + " | Puesto: " + e.getPuesto()
                            );
                        }

                        System.out.println("0. Registrar nuevo empleado");

                        opcionEmpleado = leerOpcion(scanner, 0, empleados.size());
                    }

                    if (opcionEmpleado == 0) {

                        String nombreEmpleado = leerTexto(
                        scanner, "Ingrese nombre del empleado: "
                        );

                        int dniEmpleado = leerDNI(
                        scanner, "Ingrese número de DNI: "
                        );

                        empleado = new Empleado(nombreEmpleado, dniEmpleado);

                        if (!empleadoDAO.insertar(empleado, idTienda)) {
                            throw new SQLException("No se pudo guardar el empleado.");
                        }

                        System.out.println("Empleado registrado correctamente.");

                    } else {

                        empleado = empleados.get(opcionEmpleado - 1);

                        System.out.println("Empleado seleccionado correctamente.");
                    }

                    tienda.agregarEmpleado(empleado);
                    tienda.agregarPersona(empleado);

                    System.out.println("Empleado: " + empleado.getNombre());

                } catch (SQLException e) {

                    System.out.println("Error al seleccionar el empleado: " + e.getMessage());

                    scanner.close();
                    return;
                }

                // CREAR VIDEOJUEGOS
                System.out.println("\n--- CARGA DE VIDEOJUEGOS ---");

                int cantidadVideojuegos = leerEnteroMinimo(
                scanner,
                "¿Cuántos videojuegos desea cargar? (0 para saltear): ",
                0
                );

                for (int i = 0; i < cantidadVideojuegos; i++) {

                    System.out.println("\nVideojuego " + (i + 1));

                    String nombreVideojuego = leerTexto(scanner, "Nombre: ");

                    double precioVideojuego = leerDoubleMinimo(
                    scanner,
                    "Precio: ",
                    0
                    );

                    String generoVideojuego = leerTexto(scanner, "Género: ");

                    int stockVideojuego = leerEnteroMinimo(
                    scanner,
                    "Stock: ",
                    0
                    );

                    Videojuego videojuego = new Videojuego(
                    nombreVideojuego,
                    precioVideojuego,
                    generoVideojuego,
                    stockVideojuego
                    );

                    tienda.agregarVideojuego(videojuego);

                    try {

                        boolean guardado = videojuegoDAO.insertar(videojuego, idTienda);

                        if (guardado) {
                            System.out.println("Videojuego guardado en MySQL.");
                        }

                    } catch (SQLException e) {

                        System.out.println("Error al guardar el videojuego: " + e.getMessage());
                    }
                }

                do {
                    realizarCompra(scanner, videojuegoDAO, compraDAO, idTienda, cliente, empleado);
                    System.out.println("\n=================================");
                    System.out.println("       MENU DE OPERACIONES");
                    System.out.println("=================================");
                    System.out.println("1. Otra compra con el mismo cliente y empleado");
                    System.out.println("2. Cambiar cliente o empleado");
                    System.out.println("3. Volver al inicio (seleccionar o crear tienda)");
                    System.out.println("4. Salir del sistema");
                    opcionMenu = leerOpcion(scanner, 1, 4);
                } while (opcionMenu == 1);
            } while (opcionMenu == 2);
        }
        System.out.println("\nGracias por utilizar el sistema.");
        scanner.close();
    }

    // REALIZAR UNA COMPRA
    public static void realizarCompra(Scanner scanner, VideojuegoDAO videojuegoDAO,
    CompraDAO compraDAO, int idTienda, Cliente cliente, Empleado empleado) {
        // CARGAR CATALOGO
        ArrayList<Videojuego> videojuegosBD = new ArrayList<>();

        try {

            videojuegosBD = videojuegoDAO.listar(idTienda);

            videojuegosBD.sort(
            Comparator.comparing(
            Videojuego::getNombre,
            String.CASE_INSENSITIVE_ORDER
            )
            );

            System.out.println(
            "\nVideojuegos disponibles en el catálogo: "
            + videojuegosBD.size()
            );

        } catch (SQLException e) {

            System.out.println(
            "Error al consultar videojuegos: " + e.getMessage()
            );
        }


        // COMPROBAR SI HAY VIDEOJUEGOS
        if (videojuegosBD.isEmpty()) {

            System.out.println("\nNo se puede realizar una compra porque no hay videojuegos disponibles.");

            return;
        }

        // CREAR COMPRA
        System.out.println("\n--- NUEVA COMPRA ---");

        int numeroCompra;

        try {

            numeroCompra = compraDAO.obtenerSiguienteNumero();

            System.out.println("Número de compra: " + numeroCompra);

        } catch (SQLException e) {

            System.out.println("Error al generar la compra: " + e.getMessage());

            return;
        }

        Compra compra = new Compra(numeroCompra);


        // SELECCIONAR VIDEOJUEGOS
        int cantidadCompra = leerEnteroMinimo(
        scanner,
        "¿Cuántos videojuegos desea comprar? ",
        1
        );

        for (int i = 0; i < cantidadCompra; i++) {

            System.out.println(
            "\nSeleccionando videojuego "
            + (i + 1) + " de " + cantidadCompra
            );

            Videojuego seleccionado = seleccionarVideojuego(
            scanner, videojuegosBD
            );

            compra.agregarVideojuego(seleccionado);

            System.out.println(
            "Videojuego agregado: " + seleccionado.getNombre()
            );
        }



        // CALCULAR TOTAL
        compra.calcularTotal();

        boolean tieneDinero = cliente.getDinero() >= compra.getTotal();

        boolean hayStock = true;

        for (Videojuego videojuego : compra.getVideojuegos()) {

            int cantidadSeleccionada = 0;

            for (Videojuego otro : compra.getVideojuegos()) {

                if (videojuego.getIdVideojuego() == otro.getIdVideojuego()) {
                    cantidadSeleccionada++;
                }
            }

            if (videojuego.getStock() < cantidadSeleccionada) {
                hayStock = false;
            }
        }

        if (tieneDinero && hayStock) {
            try {
                if (!compraDAO.registrar(compra, cliente, empleado)) {
                    throw new SQLException("No se pudo registrar la compra.");
                }
            } catch (SQLException e) {
                System.out.println("No se pudo realizar la compra: " + e.getMessage());
                return;
            }

            cliente.gastar(compra.getTotal());
            for (Videojuego videojuego : compra.getVideojuegos()) {
                videojuego.vender();
            }
            System.out.println("\nCompra realizada correctamente.");
            System.out.println("Dinero restante: $" + cliente.getDinero());
            System.out.println("Total de la compra: $" + compra.getTotal());
            compra.imprimir();
        } else {
            System.out.println("\nNo se pudo realizar la compra.");
            if (!tieneDinero) {
                System.out.println("El cliente no tiene suficiente dinero.");
            }
            if (!hayStock) {
                System.out.println("No hay suficiente stock para la cantidad solicitada.");
            }
        }
    }

    // =========================================
    // METODOS AUXILIARES PARA VALIDAR ENTRADAS
    // =========================================

    // Leer texto y evitar que quede vacío
    public static String leerTexto(Scanner scanner, String mensaje) {

        String texto;

        do {

            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("El texto no puede estar vacío.");
            }

        } while (texto.isEmpty());

        return texto;
    }

    // Leer números enteros sin permitir letras
    public static int leerEntero(Scanner scanner, String mensaje) {

        int numero;

        while (true) {

            try {

                System.out.print(mensaje);
                numero = scanner.nextInt();
                scanner.nextLine();

                return numero;

            } catch (InputMismatchException e) {

                System.out.println("Error: debe ingresar un número entero.");
                scanner.nextLine();
            }
        }
    }

    // Leer enteros con un mínimo permitido
    public static int leerEnteroMinimo(
    Scanner scanner,
    String mensaje,
    int minimo
    ) {

        int numero;

        do {

            numero = leerEntero(scanner, mensaje);

            if (numero < minimo) {
                System.out.println("El número debe ser como mínimo " + minimo + ".");
            }

        } while (numero < minimo);

        return numero;
    }

    // Leer números decimales sin permitir texto
    public static double leerDouble(Scanner scanner, String mensaje) {

        double numero;

        while (true) {

            try {

                System.out.print(mensaje);
                numero = scanner.nextDouble();
                scanner.nextLine();

                if (!Double.isFinite(numero)) {
                    System.out.println("Error: debe ingresar un número válido.");
                    continue;
                }

                return numero;

            } catch (InputMismatchException e) {

                System.out.println("Error: debe ingresar un número válido.");
                scanner.nextLine();
            }
        }
    }

    // Leer decimales con un mínimo permitido
    public static double leerDoubleMinimo(
    Scanner scanner,
    String mensaje,
    double minimo
    ) {

        double numero;

        do {

            numero = leerDouble(scanner, mensaje);

            if (numero < minimo) {
                System.out.println("El valor debe ser como mínimo " + minimo + ".");
            }

        } while (numero < minimo);

        return numero;
    }

    // Validar DNI de ocho dígitos
    public static int leerDNI(Scanner scanner, String mensaje) {

        int dni;

        do {

            dni = leerEntero(scanner, mensaje);

            if (dni < 10000000 || dni > 99999999) {
                System.out.println("DNI inválido. Debe tener exactamente 8 dígitos.");
            }

        } while (dni < 10000000 || dni > 99999999);

        return dni;
    }

    // Validar opciones de menú
    public static int leerOpcion(Scanner scanner, int minimo, int maximo) {
        int opcion;
        do {
            opcion = leerEntero(scanner, "Seleccione una opción: ");
            if (opcion < minimo || opcion > maximo) {
                System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion < minimo || opcion > maximo);
        return opcion;
    }


    // BUSCAR Y SELECCIONAR VIDEOJUEGOS
    public static Videojuego seleccionarVideojuego(
    Scanner scanner,
    ArrayList<Videojuego> videojuegos) {

        int pagina = 0;
        int porPagina = 10;

        ArrayList<Videojuego> resultados =
        new ArrayList<>(videojuegos);

        while (true) {

            int totalPaginas = Math.max(
            1,
            (resultados.size() + porPagina - 1) / porPagina
            );

            int inicio = pagina * porPagina;

            int fin = Math.min(
            inicio + porPagina,
            resultados.size()
            );

            System.out.println("\n--- CATALOGO DE VIDEOJUEGOS ---");

            for (int i = inicio; i < fin; i++) {

                Videojuego v = resultados.get(i);

                System.out.println(
                (i - inicio + 1) + ". " + v.getNombre()
                + " | Precio: $" + v.getPrecio()
                + " | Stock: " + v.getStock()
                );
            }

            if (resultados.isEmpty()) {
                System.out.println("No se encontraron videojuegos.");
            }

            System.out.println(
            "\nPágina " + (pagina + 1)
            + " de " + totalPaginas
            + " | Resultados: " + resultados.size()
            );

            if (pagina < totalPaginas - 1) {
                System.out.println("N. Página siguiente");
            }

            if (pagina > 0) {
                System.out.println("A. Página anterior");
            }

            System.out.println("B. Buscar por nombre");
            System.out.println("0. Restablecer catálogo");

            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine().trim();

            if (opcion.equalsIgnoreCase("N")) {

                if (pagina < totalPaginas - 1) {
                    pagina++;
                }

            } else if (opcion.equalsIgnoreCase("A")) {

                if (pagina > 0) {
                    pagina--;
                }

            } else if (opcion.equalsIgnoreCase("B")) {

                System.out.print("Ingrese nombre del videojuego: ");

                String busqueda =
                scanner.nextLine().trim().toLowerCase();

                resultados.clear();

                for (Videojuego v : videojuegos) {

                    if (v.getNombre().toLowerCase().contains(busqueda)) {
                        resultados.add(v);
                    }
                }

                pagina = 0;

            } else if (opcion.equals("0")) {

                resultados = new ArrayList<>(videojuegos);
                pagina = 0;

            } else {

                try {

                    int numero = Integer.parseInt(opcion);

                    if (numero >= 1 && numero <= fin - inicio) {

                        return resultados.get(inicio + numero - 1);
                    }

                    System.out.println("Opción inválida.");

                } catch (NumberFormatException e) {

                    System.out.println("Opción inválida.");
                }
            }
        }
    }

}

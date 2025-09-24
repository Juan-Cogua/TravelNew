import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import model.Customer;
import model.Shedule;
import model.PackOfTravel;
import Pay.CreditCard;
import Pay.BankTransfer;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        Map<String, Customer> clientes = new HashMap<>();
        Customer cliente = null;

        int opcion;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Cargar los paquetes de viaje desde archivo");
            System.out.println("2. Registrar un nuevo cliente");
            System.out.println("3. Seleccionar uno o varios paquetes de viaje para crear una Reserva.");
            System.out.println("4. Elegir un método de pago (Tarjeta o Transferencia)");
            System.out.println("5. Guardar la reserva en archivo");
            System.out.println("6. Mostrar todas las reservas realizadas por un cliente");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 
                switch (opcion) {
                    case 1:
                        PackOfTravel.cargarPackOfTravel("packOfTravel.txt");
                        System.out.println("Paquetes cargados: " + PackOfTravel.getPaquetes().size());
                        for (PackOfTravel p : PackOfTravel.getPaquetes()) {
                            p.mostrarPaquete();
                        }
                        break;
                    case 2:
                        System.out.print("Ingrese ID del cliente:");
                        String id = scanner.nextLine();
                        System.out.print("Ingrese nombre:");
                        String nombre = scanner.nextLine();
                        System.out.print("Ingrese correo:");
                        String correo = scanner.nextLine();
                        System.out.print("Ingrese teléfono:");
                        String telefono = scanner.nextLine();

                        cliente = new Customer(id, nombre, correo, telefono);
                        clientes.put(id, cliente);
                        System.out.println("Cliente registrado correctamente.");
                        break;
                    case 3:
                        if (cliente == null) {
                            System.out.println("Primero debe registrar un cliente.");
                            break;
                        }
                        String idReserva = "R" + (cliente.getReservas().size() + 1);
                        java.time.LocalDate fechaReserva = java.time.LocalDate.now();
                        java.time.LocalDate fechaViaje = fechaReserva.plusDays(10);
                        double costoTotal = 0.0;

                        // Cambia aquí:
                        Shedule reserva = new Shedule(
                            idReserva,
                            fechaReserva.atStartOfDay(),
                            fechaViaje.atStartOfDay(),
                            costoTotal
                        );

                        System.out.println("Seleccione paquetes por ID (escriba 'fin' para terminar):");
                        for (PackOfTravel p : PackOfTravel.getPaquetes()) {
                            p.mostrarPaquete();
                        }
                        while (true) {
                            String idPaquete = scanner.nextLine();
                            if (idPaquete.equalsIgnoreCase("fin")) break;
                            PackOfTravel paquete = PackOfTravel.getPaquetes().stream()
                                .filter(p -> p.getIdPack().equals(idPaquete))
                                .findFirst().orElse(null);
                            if (paquete != null && paquete.getQuantityAvailable() > 0) {
                                reserva.agregarPaquete(paquete);
                                paquete.descontarDisponibilidad(1);
                                System.out.println("Paquete añadido.");
                            } else {
                                System.out.println("ID inválido o sin disponibilidad.");
                            }
                        }
                        double costo = reserva.calcularCosto();
                        reserva.setCosTotal(costo);
                        cliente.registrarReserva(reserva);
                        // Después de crear la reserva:
                        reserva.setCliente(cliente);
                        System.out.println("Reserva creada. Costo total: " + costo);
                        break;
                    case 4:
                        if (cliente == null || cliente.getReservas().isEmpty()) {
                            System.out.println("Primero debe crear una reserva.");
                            break;
                        }
                        Shedule ultimaReserva = cliente.getReservas().get(cliente.getReservas().size() - 1);
                        System.out.println("Seleccione método de pago: 1) Tarjeta  2) Transferencia");
                        int metodo = scanner.nextInt();
                        scanner.nextLine(); 
                        if (metodo == 1) {
                            System.out.print("Número de tarjeta: ");
                            int numero = Integer.parseInt(scanner.nextLine());
                            System.out.print("CVV: ");
                            byte cvv = Byte.parseByte(scanner.nextLine());
                            ultimaReserva.setMetodoPago(new Pay.CreditCard(
                                "P" + ultimaReserva.getIdReser(),
                                ultimaReserva.getCosTotal(),
                                cliente.getName(),
                                numero,
                                cvv
                            ));
                        } else if (metodo == 2) {
                            System.out.print("Número de cuenta: ");
                            int cuenta = Integer.parseInt(scanner.nextLine());
                            System.out.print("Código de banco: ");
                            byte banco = Byte.parseByte(scanner.nextLine());
                            ultimaReserva.setMetodoPago(
                                new Pay.BankTransfer(
                                    "P" + ultimaReserva.getIdReser(),
                                    ultimaReserva.getCosTotal(),
                                    cliente.getName(),
                                    cuenta,
                                    banco
                                )
                            );
                        } else {
                            System.out.println("Opción inválida.");
                            break;
                        }
                        System.out.println("Método de pago asignado.");
                        break;
                    case 5:
                        if (cliente == null || cliente.getReservas().isEmpty()) {
                            System.out.println("No hay reserva para guardar.");
                            break;
                        }
                        Shedule reservaGuardar = cliente.getReservas().get(cliente.getReservas().size() - 1);
                        try (java.io.FileWriter fw = new java.io.FileWriter("reservas.txt", true)) {
                            fw.write(reservaGuardar.getIdReser() + "," +
                                cliente.getId() + "," +
                                reservaGuardar.getDateReser() + "," +
                                reservaGuardar.getDateTravel() + "," +
                                reservaGuardar.getCosTotal() + "\n");
                            System.out.println("Reserva guardada en archivo.");
                        } catch (java.io.IOException e) {
                            System.out.println("Error al guardar reserva: " + e.getMessage());
                        }
                        break;
                    case 6:
                        System.out.print("Ingrese el ID del cliente: ");
                        String idBuscar = scanner.nextLine();
                        Customer buscado = clientes.get(idBuscar);
                        if (buscado != null) {
                            buscado.mostrarReservas();
                        } else {
                            System.out.println("Cliente no encontrado o sin reservas.");
                        }
                        break;
                    case 7:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                } 
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); 
                opcion = 0;
            } 
        } while (opcion != 7);
        scanner.close();
    }
}


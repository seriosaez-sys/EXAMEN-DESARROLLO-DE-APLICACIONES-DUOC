package app;

import data.GestorDatos;
import exceptions.RutInvalidoException;
import model.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorDatos gestor = new GestorDatos();
        gestor.inicializarDesdeArchivos("data/personas.txt", "data/paquetes.txt");

        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== SISTEMA DE GESTION LLANQUIHUE TOUR ===");
            System.out.println("1. Listar todos los registros (Polimorfismo + instanceof)");
            System.out.println("2. Registrar nuevo cliente (Validacion RUT)");
            System.out.println("3. Filtrar paquetes turisticos por categoria");
            System.out.println("4. Crear reserva (Orden de compra)");
            System.out.println("5. Ver reservas realizadas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    mostrarTodosLosRegistros(gestor);
                    break;
                case 2:
                    registrarNuevoCliente(sc, gestor);
                    break;
                case 3:
                    filtrarPaquetes(sc, gestor);
                    break;
                case 4:
                    crearReserva(sc, gestor);
                    break;
                case 5:
                    for (Reserva r : gestor.getReservas()) {
                        System.out.println("\n" + r);
                    }
                    if (gestor.getReservas().isEmpty()) {
                        System.out.println("No hay reservas registradas.");
                    }
                    break;
                case 0:
                    System.out.println("Cerrando sistema Llanquihue Tour...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
        sc.close();
    }

    private static void mostrarTodosLosRegistros(GestorDatos gestor) {
        int clientes = 0, guias = 0, proveedores = 0, paquetes = 0;
        System.out.println("\n--- LISTADO GENERAL ---");
        for (Registrable r : gestor.getRegistros()) {
            System.out.println(r.mostrarDatos());
            if (r instanceof Cliente) clientes++;
            else if (r instanceof GuiaTuristico) guias++;
            else if (r instanceof Proveedor) proveedores++;
            else if (r instanceof PaqueteTuristico) paquetes++;
        }
        System.out.printf("Resumen -> Clientes: %d | Guias: %d | Proveedores: %d | Paquetes: %d%n",
                clientes, guias, proveedores, paquetes);
    }

    private static void registrarNuevoCliente(Scanner sc, GestorDatos gestor) {
        try {
            System.out.print("RUT (ej: 12345678-9): ");
            Rut rut = new Rut(sc.nextLine());
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Calle: ");
            String calle = sc.nextLine();
            System.out.print("Comuna: ");
            String comuna = sc.nextLine();
            System.out.print("Categoria (Nuevo/Frecuente/VIP): ");
            String categoria = sc.nextLine();

            Cliente nuevo = new Cliente(rut, nombre, email, new Direccion(calle, comuna), categoria);
            gestor.agregarRegistro(nuevo);
        } catch (RutInvalidoException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        }
    }

    private static void filtrarPaquetes(Scanner sc, GestorDatos gestor) {
        System.out.print("Ingrese categoria (Lacustre, Gastronomico, Excursion, Cultural): ");
        String cat = sc.nextLine();
        List<PaqueteTuristico> filtrados = gestor.filtrarPaquetesPorCategoria(cat);
        if (filtrados.isEmpty()) {
            System.out.println("No se encontraron paquetes para esa categoria.");
        } else {
            for (PaqueteTuristico p : filtrados) {
                System.out.println(p.mostrarDatos());
            }
        }
    }

    private static void crearReserva(Scanner sc, GestorDatos gestor) {
        System.out.print("Ingrese RUT del cliente registrado: ");
        String rut = sc.nextLine();
        Cliente cliente = gestor.buscarClientePorRut(rut);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        System.out.print("Ingrese codigo del paquete (ej: PK01): ");
        String cod = sc.nextLine();
        PaqueteTuristico paquete = gestor.buscarPaquetePorCodigo(cod);
        if (paquete == null) {
            System.out.println("Paquete no encontrado.");
            return;
        }

        GuiaTuristico guia = gestor.obtenerPrimerGuiaDisponible();
        String idReserva = "RES-" + (gestor.getReservas().size() + 1);
        Reserva reserva = new Reserva(idReserva, cliente, guia);
        reserva.agregarPaquete(paquete);
        gestor.agregarReserva(reserva);

        System.out.println("\nReserva creada exitosamente:");
        System.out.println(reserva);
        if (cliente.getCategoria().equalsIgnoreCase("Frecuente")) {
            System.out.println("Precio con 10% descuento cliente frecuente: $" + reserva.calcularTotal(10));
        }
    }
}

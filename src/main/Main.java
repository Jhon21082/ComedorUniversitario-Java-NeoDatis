package main;

import dao.ComedorDAO;
import modelo.Estudiante;
import modelo.Menu;
import modelo.Ticket;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ComedorDAO dao = new ComedorDAO();
        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE COMEDOR UNIVERSITARIO =====");
            System.out.println("1. Registrar Estudiante");
            System.out.println("2. Listar Estudiantes");
            System.out.println("3. Registrar Menú");
            System.out.println("4. Listar Menús");
            System.out.println("5. Emitir Ticket de Comida");
            System.out.println("6. Listar Tickets Emitidos");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Código: ");
                    String cod = sc.nextLine();
                    System.out.print("Nombres: ");
                    String nom = sc.nextLine();
                    System.out.print("Carrera: ");
                    String car = sc.nextLine();
                    if (dao.guardarEstudiante(new Estudiante(cod, nom, car, true))) {
                        System.out.println("Estudiante registrado correctamente.");
                    } else {
                        System.out.println("Ya existe un estudiante con ese código.");
                    }
                    break;
                case 2:
                    System.out.println("\n--- ESTUDIANTES ---");
                    for (Estudiante e : dao.listarEstudiantes()) {
                        System.out.println(e);
                    }
                    break;
                case 3:
                    System.out.print("ID del menú (número): ");
                    int idMenu = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Fecha (ej. 24/12/2026): ");
                    String fecha = sc.nextLine();
                    System.out.print("Tipo (Desayuno/Almuerzo/Cena): ");
                    String tipo = sc.nextLine();
                    System.out.print("Plato principal: ");
                    String plato = sc.nextLine();
                    System.out.print("Stock disponible: ");
                    int stock = sc.nextInt();
                    sc.nextLine();
                    dao.guardarMenu(new Menu(idMenu, fecha, tipo, plato, stock));
                    System.out.println("Menú registrado.");
                    break;
                case 4:
                    System.out.println("\n--- MENÚS ---");
                    for (Menu m : dao.listarMenus()) {
                        System.out.println(m);
                    }
                    break;
                case 5:
                    System.out.print("Código del estudiante: ");
                    String codEst = sc.nextLine();
                    System.out.print("ID del menú: ");
                    int idM = sc.nextInt();
                    sc.nextLine();
                    String hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                    System.out.println(dao.emitirTicket(codEst, idM, hora));
                    break;
                case 6:
                    System.out.println("\n--- TICKETS EMITIDOS ---");
                    for (Ticket t : dao.listarTickets()) {
                        System.out.println(t);
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
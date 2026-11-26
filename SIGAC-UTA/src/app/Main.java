package app;

import java.util.Scanner;
import modelo.*;
import pruebas.PruebasSigac;
import servicios.SigacService;

public class Main {
    public static void main(String[] args) {
        SigacService service = new SigacService();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n===== SIGAC-UTA =====");
            System.out.println("1. Cargar Caso Integrador Obligatorio");
            System.out.println("2. Ejecutar Suite de Pruebas (Caso + Extremas + Erroneas)");
            System.out.println("3. Registrar Estudiante (M1/M3)");
            System.out.println("4. Eliminar Estudiante (M1/M3)");
            System.out.println("5. Comparar Busqueda Vector vs ABB");
            System.out.println("6. Ver Recorridos ABB y Jerarquia Academica (M3)");
            System.out.println("7. Atender Solicitud FIFO / Deshacer LIFO (M2)");
            System.out.println("8. Consultar Red de Laboratorios BFS/DFS (M4)");
            System.out.println("9. Recomendar Contactos Sociales (M5)");
            System.out.println("10. Listar Estudiantes (M1)");
            System.out.println("11. Actualizar Estudiante (M1)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
                switch (opcion) {
                    case 1 -> {
                        service.cargarCasoIntegrador();
                        System.out.println("Caso integrador cargado correctamente.");
                    }
                    case 2 -> PruebasSigac.ejecutarTodas();
                    case 3 -> {
                        System.out.print("Matricula: ");
                        int m = Integer.parseInt(sc.nextLine());
                        System.out.print("Nombre: ");
                        String n = sc.nextLine();
                        boolean ok = service.registrarEstudiante(new Estudiante(m, n, "Ingenieria en Software"));
                        System.out.println(ok ? "Registrado." : "Error: duplicado o invalido.");
                    }
                    case 4 -> {
                        System.out.print("Matricula a eliminar: ");
                        int m = Integer.parseInt(sc.nextLine());
                        System.out.println(service.eliminarEstudiante(m) ? "Eliminado." : "No encontrado.");
                    }
                    case 5 -> {
                        System.out.print("Matricula a buscar: ");
                        int m = Integer.parseInt(sc.nextLine());
                        System.out.println(service.compararBusquedas(m));
                    }
                    case 6 -> {
                        System.out.println("Inorden:  " + service.abb.inorden());
                        System.out.println("Preorden: " + service.abb.preorden());
                        System.out.println("Posorden: " + service.abb.posorden());
                        System.out.println("\nJerarquia:\n" + service.jerarquia.imprimirJerarquia());
                    }
                    case 7 -> {
                        System.out.println("Siguiente FIFO: " + service.cola.desencolar());
                        System.out.println("Deshacer LIFO:  " + service.deshacerUltimaOperacion());
                    }
                    case 8 -> {
                        System.out.print("Equipo origen (ej. PC1): ");
                        String eq = sc.nextLine();
                        System.out.println("BFS: " + service.redLab.bfs(eq));
                        System.out.println("DFS: " + service.redLab.dfs(eq));
                        System.out.println("No alcanzables: " + service.redLab.obtenerNoAlcanzables(eq));
                    }
                    case 9 -> {
                        System.out.print("Usuario (ej. Ana): ");
                        String u = sc.nextLine();
                        System.out.println("Recomendaciones: " + service.redSocial.recomendarContactos(u));
                    }
                    case 10 -> {
                        System.out.println("\n--- Lista de Estudiantes ---");
                        System.out.println(service.lista.listar());
                    }
                    case 11 -> {
                        System.out.print("Matrícula a actualizar: ");
                        int m = Integer.parseInt(sc.nextLine());
                        System.out.print("Nuevo nombre: ");
                        String nuevoNombre = sc.nextLine();
                        System.out.print("Nueva carrera: ");
                        String nuevaCarrera = sc.nextLine();
                        boolean ok = service.lista.actualizar(m, nuevoNombre, nuevaCarrera);
                        System.out.println(ok ? "Estudiante actualizado." : "No encontrado.");
                    }
                    case 0 -> System.out.println("Saliendo de SIGAC-UTA...");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (Exception e) {
                System.out.println("Error de entrada: " + e.getMessage());
            }
        }
        sc.close();
    }
}
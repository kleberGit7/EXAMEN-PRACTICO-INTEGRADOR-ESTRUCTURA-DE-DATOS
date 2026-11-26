package pruebas;

import modelo.*;
import servicios.SigacService;

public class PruebasSigac {
    public static void ejecutarTodas() {
        System.out.println("=== EJECUCION DEL CASO INTEGRADOR OBLIGATORIO ===");
        SigacService s = new SigacService();
        s.cargarCasoIntegrador();

        System.out.println("1. Inorden ABB inicial: " + s.abb.inorden());
        System.out.println("   Comparacion busqueda 80: " + s.compararBusquedas(80));

        s.eliminarEstudiante(30);
        System.out.println("2. Inorden ABB tras eliminar 30: " + s.abb.inorden());

        System.out.println("3. Procesando 3 solicitudes FIFO:");
        for (int i = 0; i < 3; i++) {
            System.out.println("   Atendida: " + s.cola.desencolar());
        }
        System.out.println("   Recuperando 2 operaciones LIFO:");
        System.out.println("   -> " + s.deshacerUltimaOperacion());
        System.out.println("   -> " + s.deshacerUltimaOperacion());

        System.out.println("4. BFS desde PC1: " + s.redLab.bfs("PC1"));
        System.out.println("   DFS desde PC1: " + s.redLab.dfs("PC1"));
        System.out.println("   No alcanzables desde PC1: " + s.redLab.obtenerNoAlcanzables("PC1"));

        System.out.println("5. Recomendaciones para Ana: " + s.redSocial.recomendarContactos("Ana"));

        s.redLab.eliminarConexion("SW1", "SRV1");
        System.out.println("6. Tras eliminar SW1 -> SRV1:");
        System.out.println("   Nuevo BFS desde PC1: " + s.redLab.bfs("PC1"));
        System.out.println("   Nuevos no alcanzables: " + s.redLab.obtenerNoAlcanzables("PC1"));

        System.out.println("\n=== PRUEBAS EXTREMAS Y ERRONEAS ===");
        System.out.println("- Duplicado matricula 50 (esperado false): " +
                s.registrarEstudiante(new Estudiante(50, "Duplicado", "Ingenieria en Software")));
        System.out.println("- Eliminar matricula inexistente 999 (esperado false): " +
                s.eliminarEstudiante(999));
        System.out.println("- Desencolar cola vacia (esperado null): " + s.cola.desencolar());
        System.out.println("- BFS equipo inexistente: " + s.redLab.bfs("PC99"));
        System.out.println("- Recomendar usuario inexistente: " + s.redSocial.recomendarContactos("Zoe"));
    }
}
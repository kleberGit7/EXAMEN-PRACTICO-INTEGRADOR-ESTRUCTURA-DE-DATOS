package servicios;

import estructuras.*;
import modelo.*;

public class SigacService {
    public VectorEstudiantes vector = new VectorEstudiantes(10);
    public ListaEnlazadaEstudiantes lista = new ListaEnlazadaEstudiantes();
    public ColaSolicitudes cola = new ColaSolicitudes();
    public PilaHistorial pila = new PilaHistorial();
    public ArbolGeneralAcademico jerarquia = new ArbolGeneralAcademico("UTA");
    public ArbolBinarioBusqueda abb = new ArbolBinarioBusqueda();
    public GrafoLaboratorio redLab = new GrafoLaboratorio();
    public GrafoSocial redSocial = new GrafoSocial();

    public SigacService() {
        jerarquia.agregarHijo("UTA", "FISEI");
        jerarquia.agregarHijo("FISEI", "Ingenieria en Software");
    }

    public boolean registrarEstudiante(Estudiante e) {
        if (e == null || abb.buscar(e.getMatricula()) != null)
            return false;
        vector.insertar(e);
        lista.insertar(e);
        abb.insertar(e);
        jerarquia.agregarHijo(e.getCarrera(), e.toString());
        pila.apilar(new OperacionHistorial("INSERTAR", e));
        return true;
    }

    public boolean eliminarEstudiante(int matricula) {
        Estudiante e = abb.buscar(matricula);
        if (e == null)
            return false;
        vector.eliminar(matricula);
        lista.eliminar(matricula);
        abb.eliminar(matricula);
        pila.apilar(new OperacionHistorial("ELIMINAR", e));
        return true;
    }

    public String deshacerUltimaOperacion() {
        OperacionHistorial op = pila.desapilar();
        if (op == null)
            return "Historial vacio: no hay operaciones para deshacer.";
        Estudiante e = op.getEstudiante();
        if (op.getTipo().equals("INSERTAR")) {
            vector.eliminar(e.getMatricula());
            lista.eliminar(e.getMatricula());
            abb.eliminar(e.getMatricula());
            return "Deshecho INSERTAR -> Se elimino " + e;
        } else {
            vector.insertar(e);
            lista.insertar(e);
            abb.insertar(e);
            return "Deshecho ELIMINAR -> Se restauro " + e;
        }
    }

    public String compararBusquedas(int matricula) {
        int compVector = vector.contarComparacionesBusqueda(matricula);
        Estudiante encontrado = abb.buscar(matricula);
        int compAbb = abb.getComparacionesUltimaBusqueda();
        return "Buusqueda matricula " + matricula + " -> " +
                (encontrado != null ? "ENCONTRADO" : "NO ENCONTRADO") +
                " | Comparaciones Vector (O(n)): " + compVector +
                " | Comparaciones ABB (O(log n)): " + compAbb;
    }

    public void cargarCasoIntegrador() {
        int[] matriculas = { 50, 30, 70, 20, 40, 60, 80 };
        for (int m : matriculas) {
            registrarEstudiante(new Estudiante(m, "Est-" + m, "Ingeniería en Software"));
        }

        cola.encolar(new Solicitud("S1", "Reserva Lab Redes"));
        cola.encolar(new Solicitud("S2", "Mantenimiento PC1"));
        cola.encolar(new Solicitud("S3", "Instalación JDK"));

        String[] equipos = { "PC1", "SW1", "SRV1", "PC2", "PC3", "PC4" };
        for (String eq : equipos)
            redLab.agregarEquipo(eq);
        redLab.agregarConexion("PC1", "SW1", 10);
        redLab.agregarConexion("SW1", "SRV1", 5);
        redLab.agregarConexion("SRV1", "PC2", 15);
        redLab.agregarConexion("PC1", "PC3", 20);

        String[] usuarios = { "Ana", "Beto", "Carla", "Diego", "Elena" };
        for (String u : usuarios)
            redSocial.agregarUsuario(u);
        redSocial.registrarAmistad("Ana", "Beto");
        redSocial.registrarAmistad("Ana", "Carla");
        redSocial.registrarAmistad("Beto", "Diego");
        redSocial.registrarAmistad("Carla", "Diego");
        redSocial.registrarAmistad("Carla", "Elena");
    }
}
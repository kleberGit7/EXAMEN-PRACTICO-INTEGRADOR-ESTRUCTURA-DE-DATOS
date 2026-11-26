package estructuras;

import modelo.Estudiante;

public class ListaEnlazadaEstudiantes {
    private static class Nodo {
        Estudiante dato;
        Nodo siguiente;

        Nodo(Estudiante dato) {
            this.dato = dato;
        }
    }

    private Nodo cabeza;
    private int tamano;

    public boolean insertar(Estudiante e) {
        if (e == null || buscarPorMatricula(e.getMatricula()) != null)
            return false;
        Nodo nuevo = new Nodo(e);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null)
                actual = actual.siguiente;
            actual.siguiente = nuevo;
        }
        tamano++;
        return true;
    }

    public Estudiante buscarPorMatricula(int matricula) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.getMatricula() == matricula)
                return actual.dato;
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean actualizar(int matricula, String nuevoNombre, String nuevaCarrera) {
        Estudiante e = buscarPorMatricula(matricula);
        if (e == null)
            return false;
        e.setNombre(nuevoNombre);
        e.setCarrera(nuevaCarrera);
        return true;
    }

    public boolean eliminar(int matricula) {
        if (cabeza == null)
            return false;
        if (cabeza.dato.getMatricula() == matricula) {
            cabeza = cabeza.siguiente;
            tamano--;
            return true;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato.getMatricula() == matricula) {
                actual.siguiente = actual.siguiente.siguiente;
                tamano--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public int getTamano() {
        return tamano;
    }

    public String listar() {
        if (cabeza == null)
            return "Lista vacia.";
        StringBuilder sb = new StringBuilder();
        Nodo actual = cabeza;
        while (actual != null) {
            sb.append(actual.dato).append("\n");
            actual = actual.siguiente;
        }
        return sb.toString();
    }
}
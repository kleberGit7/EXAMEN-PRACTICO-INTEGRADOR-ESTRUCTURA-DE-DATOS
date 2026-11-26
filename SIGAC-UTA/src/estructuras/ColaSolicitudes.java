package estructuras;

import modelo.Solicitud;

public class ColaSolicitudes {
    private static class Nodo {
        Solicitud dato;
        Nodo siguiente;

        Nodo(Solicitud dato) {
            this.dato = dato;
        }
    }

    private Nodo frente;
    private Nodo fin;
    private int tamano;

    public void encolar(Solicitud s) {
        if (s == null)
            throw new IllegalArgumentException("Solicitud nula.");
        Nodo nuevo = new Nodo(s);
        if (fin == null) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        tamano++;
    }

    public Solicitud desencolar() {
        if (estaVacia())
            return null;
        Solicitud s = frente.dato;
        frente = frente.siguiente;
        if (frente == null)
            fin = null;
        tamano--;
        return s;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamano() {
        return tamano;
    }
}
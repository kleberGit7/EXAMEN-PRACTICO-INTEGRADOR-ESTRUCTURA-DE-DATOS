package estructuras;

import modelo.OperacionHistorial;

public class PilaHistorial {
    private static class Nodo {
        OperacionHistorial dato;
        Nodo siguiente;

        Nodo(OperacionHistorial dato) {
            this.dato = dato;
        }
    }

    private Nodo tope;
    private int tamano;

    public void apilar(OperacionHistorial op) {
        if (op == null)
            throw new IllegalArgumentException("Operacion nula.");
        Nodo nuevo = new Nodo(op);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamano++;
    }

    public OperacionHistorial desapilar() {
        if (estaVacia())
            return null;
        OperacionHistorial op = tope.dato;
        tope = tope.siguiente;
        tamano--;
        return op;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public int getTamano() {
        return tamano;
    }
}
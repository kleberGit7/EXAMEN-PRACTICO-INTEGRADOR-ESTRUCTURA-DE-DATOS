package estructuras;

import modelo.Estudiante;

public class ArbolBinarioBusqueda {
    private static class NodoABB {
        Estudiante dato;
        NodoABB izq, der;

        NodoABB(Estudiante dato) {
            this.dato = dato;
        }
    }

    private NodoABB raiz;
    private int comparacionesUltimaBusqueda;

    public boolean insertar(Estudiante e) {
        if (e == null || buscar(e.getMatricula()) != null)
            return false;
        raiz = insertarRec(raiz, e);
        return true;
    }

    private NodoABB insertarRec(NodoABB nodo, Estudiante e) {
        if (nodo == null)
            return new NodoABB(e);
        if (e.getMatricula() < nodo.dato.getMatricula()) {
            nodo.izq = insertarRec(nodo.izq, e);
        } else if (e.getMatricula() > nodo.dato.getMatricula()) {
            nodo.der = insertarRec(nodo.der, e);
        }
        return nodo;
    }

    public Estudiante buscar(int matricula) {
        comparacionesUltimaBusqueda = 0;
        NodoABB actual = raiz;
        while (actual != null) {
            comparacionesUltimaBusqueda++;
            if (matricula == actual.dato.getMatricula())
                return actual.dato;
            actual = (matricula < actual.dato.getMatricula()) ? actual.izq : actual.der;
        }
        return null;
    }

    public int getComparacionesUltimaBusqueda() {
        return comparacionesUltimaBusqueda;
    }

    public boolean eliminar(int matricula) {
        if (buscar(matricula) == null)
            return false;
        raiz = eliminarRec(raiz, matricula);
        return true;
    }

    private NodoABB eliminarRec(NodoABB nodo, int matricula) {
        if (nodo == null)
            return null;
        if (matricula < nodo.dato.getMatricula()) {
            nodo.izq = eliminarRec(nodo.izq, matricula);
        } else if (matricula > nodo.dato.getMatricula()) {
            nodo.der = eliminarRec(nodo.der, matricula);
        } else {
            // Caso 1 y 2: hoja o un solo hijo
            if (nodo.izq == null)
                return nodo.der;
            if (nodo.der == null)
                return nodo.izq;
            NodoABB sucesor = encontrarMinimo(nodo.der);
            nodo.dato = sucesor.dato;
            nodo.der = eliminarRec(nodo.der, sucesor.dato.getMatricula());
        }
        return nodo;
    }

    private NodoABB encontrarMinimo(NodoABB nodo) {
        while (nodo.izq != null)
            nodo = nodo.izq;
        return nodo;
    }

    public String inorden() {
        StringBuilder sb = new StringBuilder();
        inordenRec(raiz, sb);
        return sb.toString().trim();
    }

    private void inordenRec(NodoABB n, StringBuilder sb) {
        if (n == null)
            return;
        inordenRec(n.izq, sb);
        if (sb.length() > 0)
            sb.append(", ");
        sb.append(n.dato.getMatricula());
        inordenRec(n.der, sb);
    }

    public String preorden() {
        StringBuilder sb = new StringBuilder();
        preordenRec(raiz, sb);
        return sb.toString().trim();
    }

    private void preordenRec(NodoABB n, StringBuilder sb) {
        if (n == null)
            return;
        if (sb.length() > 0)
            sb.append(", ");
        sb.append(n.dato.getMatricula());
        preordenRec(n.izq, sb);
        preordenRec(n.der, sb);
    }

    public String posorden() {
        StringBuilder sb = new StringBuilder();
        posordenRec(raiz, sb);
        return sb.toString().trim();
    }

    private void posordenRec(NodoABB n, StringBuilder sb) {
        if (n == null)
            return;
        posordenRec(n.izq, sb);
        posordenRec(n.der, sb);
        if (sb.length() > 0)
            sb.append(", ");
        sb.append(n.dato.getMatricula());
    }
}
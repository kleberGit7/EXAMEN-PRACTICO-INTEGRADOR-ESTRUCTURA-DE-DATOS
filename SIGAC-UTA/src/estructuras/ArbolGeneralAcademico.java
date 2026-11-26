package estructuras;

public class ArbolGeneralAcademico {
    public static class NodoGeneral {
        String nombre;
        NodoGeneral primerHijo;
        NodoGeneral siguienteHermano;

        public NodoGeneral(String nombre) {
            this.nombre = nombre;
        }
    }

    private NodoGeneral raiz;

    public ArbolGeneralAcademico(String nombreUniversidad) {
        this.raiz = new NodoGeneral(nombreUniversidad);
    }

    public boolean agregarHijo(String nombrePadre, String nombreHijo) {
        if (nombrePadre == null || nombreHijo == null)
            return false;
        NodoGeneral padre = buscar(raiz, nombrePadre);
        if (padre == null)
            return false;
        NodoGeneral nuevo = new NodoGeneral(nombreHijo);
        if (padre.primerHijo == null) {
            padre.primerHijo = nuevo;
        } else {
            NodoGeneral aux = padre.primerHijo;
            while (aux.siguienteHermano != null)
                aux = aux.siguienteHermano;
            aux.siguienteHermano = nuevo;
        }
        return true;
    }

    private NodoGeneral buscar(NodoGeneral actual, String nombre) {
        if (actual == null)
            return null;
        if (actual.nombre.equalsIgnoreCase(nombre))
            return actual;
        NodoGeneral enHijo = buscar(actual.primerHijo, nombre);
        if (enHijo != null)
            return enHijo;
        return buscar(actual.siguienteHermano, nombre);
    }

    public String imprimirJerarquia() {
        StringBuilder sb = new StringBuilder();
        imprimirRec(raiz, 0, sb);
        return sb.toString();
    }

    private void imprimirRec(NodoGeneral nodo, int nivel, StringBuilder sb) {
        if (nodo == null)
            return;
        for (int i = 0; i < nivel; i++)
            sb.append("  ");
        sb.append("- ").append(nodo.nombre).append("\n");
        imprimirRec(nodo.primerHijo, nivel + 1, sb);
        imprimirRec(nodo.siguienteHermano, nivel, sb);
    }
}
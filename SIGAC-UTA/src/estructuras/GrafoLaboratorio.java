package estructuras;

public class GrafoLaboratorio {
    private static class Arista {
        Vertice destino;
        int peso;
        Arista siguiente;

        Arista(Vertice destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    private static class Vertice {
        String id;
        Arista adyacentes;
        Vertice siguiente;
        boolean visitado;

        Vertice(String id) {
            this.id = id;
        }
    }

    private Vertice cabeza;
    private int numVertices;

    public boolean agregarEquipo(String id) {
        if (id == null || id.trim().isEmpty() || buscarVertice(id) != null)
            return false;
        Vertice nuevo = new Vertice(id.trim());
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Vertice aux = cabeza;
            while (aux.siguiente != null)
                aux = aux.siguiente;
            aux.siguiente = nuevo;
        }
        numVertices++;
        return true;
    }

    private Vertice buscarVertice(String id) {
        if (id == null)
            return null;
        Vertice aux = cabeza;
        while (aux != null) {
            if (aux.id.equalsIgnoreCase(id.trim()))
                return aux;
            aux = aux.siguiente;
        }
        return null;
    }

    public boolean agregarConexion(String origenId, String destinoId, int peso) {
        if (peso <= 0)
            return false;
        Vertice origen = buscarVertice(origenId);
        Vertice destino = buscarVertice(destinoId);
        if (origen == null || destino == null)
            return false;

        Arista a = origen.adyacentes;
        while (a != null) {
            if (a.destino == destino)
                return false;
            a = a.siguiente;
        }

        Arista nueva = new Arista(destino, peso);
        if (origen.adyacentes == null) {
            origen.adyacentes = nueva;
        } else {
            Arista aux = origen.adyacentes;
            while (aux.siguiente != null)
                aux = aux.siguiente;
            aux.siguiente = nueva;
        }
        return true;
    }

    public boolean eliminarConexion(String origenId, String destinoId) {
        Vertice origen = buscarVertice(origenId);
        Vertice destino = buscarVertice(destinoId);
        if (origen == null || destino == null || origen.adyacentes == null)
            return false;

        if (origen.adyacentes.destino == destino) {
            origen.adyacentes = origen.adyacentes.siguiente;
            return true;
        }
        Arista aux = origen.adyacentes;
        while (aux.siguiente != null) {
            if (aux.siguiente.destino == destino) {
                aux.siguiente = aux.siguiente.siguiente;
                return true;
            }
            aux = aux.siguiente;
        }
        return false;
    }

    private void reiniciarVisitados() {
        Vertice aux = cabeza;
        while (aux != null) {
            aux.visitado = false;
            aux = aux.siguiente;
        }
    }

    public String bfs(String inicioId) {
        Vertice inicio = buscarVertice(inicioId);
        if (inicio == null)
            return "Equipo no encontrado.";
        reiniciarVisitados();

        Vertice[] cola = new Vertice[numVertices];
        int frente = 0, fin = 0;

        inicio.visitado = true;
        cola[fin++] = inicio;

        StringBuilder sb = new StringBuilder();
        while (frente < fin) {
            Vertice actual = cola[frente++];
            if (sb.length() > 0)
                sb.append(" -> ");
            sb.append(actual.id);

            Arista a = actual.adyacentes;
            while (a != null) {
                if (!a.destino.visitado) {
                    a.destino.visitado = true;
                    cola[fin++] = a.destino;
                }
                a = a.siguiente;
            }
        }
        return sb.toString();
    }

    public String dfs(String inicioId) {
        Vertice inicio = buscarVertice(inicioId);
        if (inicio == null)
            return "Equipo no encontrado.";
        reiniciarVisitados();
        StringBuilder sb = new StringBuilder();
        dfsRec(inicio, sb);
        return sb.toString();
    }

    private void dfsRec(Vertice v, StringBuilder sb) {
        v.visitado = true;
        if (sb.length() > 0)
            sb.append(" -> ");
        sb.append(v.id);
        Arista a = v.adyacentes;
        while (a != null) {
            if (!a.destino.visitado)
                dfsRec(a.destino, sb);
            a = a.siguiente;
        }
    }

    public String obtenerNoAlcanzables(String inicioId) {
        if (buscarVertice(inicioId) == null)
            return "Equipo no encontrado.";
        bfs(inicioId);
        StringBuilder sb = new StringBuilder();
        Vertice aux = cabeza;
        while (aux != null) {
            if (!aux.visitado) {
                if (sb.length() > 0)
                    sb.append(", ");
                sb.append(aux.id);
            }
            aux = aux.siguiente;
        }
        return sb.length() == 0 ? "Ninguno (todos alcanzables)" : sb.toString();
    }
}
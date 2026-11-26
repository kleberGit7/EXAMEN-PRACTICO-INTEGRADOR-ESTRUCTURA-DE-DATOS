package estructuras;

public class GrafoSocial {
    private static class Amigo {
        Usuario destino;
        Amigo siguiente;

        Amigo(Usuario destino) {
            this.destino = destino;
        }
    }

    private static class Usuario {
        String nombre;
        Amigo amigos;
        Usuario siguiente;

        Usuario(String nombre) {
            this.nombre = nombre;
        }
    }

    private Usuario cabeza;
    private int numUsuarios;

    public boolean agregarUsuario(String nombre) {
        if (nombre == null || nombre.trim().isEmpty() || buscarUsuario(nombre) != null)
            return false;
        Usuario nuevo = new Usuario(nombre.trim());
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Usuario aux = cabeza;
            while (aux.siguiente != null)
                aux = aux.siguiente;
            aux.siguiente = nuevo;
        }
        numUsuarios++;
        return true;
    }

    private Usuario buscarUsuario(String nombre) {
        if (nombre == null)
            return null;
        Usuario aux = cabeza;
        while (aux != null) {
            if (aux.nombre.equalsIgnoreCase(nombre.trim()))
                return aux;
            aux = aux.siguiente;
        }
        return null;
    }

    public boolean registrarAmistad(String u1, String u2) {
        Usuario a = buscarUsuario(u1);
        Usuario b = buscarUsuario(u2);
        if (a == null || b == null || a == b)
            return false;
        if (sonAmigosDirectos(a, b))
            return false;
        agregarAristaDirigida(a, b);
        agregarAristaDirigida(b, a);
        return true;
    }

    private void agregarAristaDirigida(Usuario origen, Usuario destino) {
        Amigo nuevo = new Amigo(destino);
        if (origen.amigos == null) {
            origen.amigos = nuevo;
        } else {
            Amigo aux = origen.amigos;
            while (aux.siguiente != null)
                aux = aux.siguiente;
            aux.siguiente = nuevo;
        }
    }

    private boolean sonAmigosDirectos(Usuario a, Usuario b) {
        Amigo aux = a.amigos;
        while (aux != null) {
            if (aux.destino == b)
                return true;
            aux = aux.siguiente;
        }
        return false;
    }

    public String recomendarContactos(String nombreUsuario) {
        Usuario origen = buscarUsuario(nombreUsuario);
        if (origen == null)
            return "Usuario no encontrado.";

        String[] candidatos = new String[numUsuarios];
        int[] comunes = new int[numUsuarios];
        int totalCandidatos = 0;

        Amigo amigoDirecto = origen.amigos;
        while (amigoDirecto != null) {
            Amigo amigoDeAmigo = amigoDirecto.destino.amigos;
            while (amigoDeAmigo != null) {
                Usuario candidato = amigoDeAmigo.destino;
                if (candidato != origen && !sonAmigosDirectos(origen, candidato)) {
                    int idx = -1;
                    for (int i = 0; i < totalCandidatos; i++) {
                        if (candidatos[i].equals(candidato.nombre)) {
                            idx = i;
                            break;
                        }
                    }
                    if (idx == -1) {
                        candidatos[totalCandidatos] = candidato.nombre;
                        comunes[totalCandidatos] = 1;
                        totalCandidatos++;
                    } else {
                        comunes[idx]++;
                    }
                }
                amigoDeAmigo = amigoDeAmigo.siguiente;
            }
            amigoDirecto = amigoDirecto.siguiente;
        }

        if (totalCandidatos == 0)
            return "Sin recomendaciones disponibles.";

        for (int i = 0; i < totalCandidatos - 1; i++) {
            for (int j = 0; j < totalCandidatos - i - 1; j++) {
                if (comunes[j] < comunes[j + 1]) {
                    int tempC = comunes[j];
                    comunes[j] = comunes[j + 1];
                    comunes[j + 1] = tempC;
                    String tempN = candidatos[j];
                    candidatos[j] = candidatos[j + 1];
                    candidatos[j + 1] = tempN;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < totalCandidatos; i++) {
            if (i > 0)
                sb.append(", ");
            sb.append(candidatos[i]).append(" (").append(comunes[i]).append(" en comun)");
        }
        return sb.toString();
    }
}
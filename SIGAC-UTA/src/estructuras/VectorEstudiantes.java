package estructuras;

import modelo.Estudiante;

public class VectorEstudiantes {
    private Estudiante[] datos;
    private int tamano;

    public VectorEstudiantes(int capacidadInicial) {
        if (capacidadInicial <= 0)
            capacidadInicial = 10;
        this.datos = new Estudiante[capacidadInicial];
        this.tamano = 0;
    }

    public boolean insertar(Estudiante e) {
        if (e == null || buscarPorMatricula(e.getMatricula()) != null)
            return false;
        if (tamano == datos.length)
            redimensionar();
        datos[tamano++] = e;
        return true;
    }

    private void redimensionar() {
        Estudiante[] nuevo = new Estudiante[datos.length * 2];
        for (int i = 0; i < tamano; i++)
            nuevo[i] = datos[i];
        datos = nuevo;
    }

    public Estudiante buscarPorMatricula(int matricula) {
        for (int i = 0; i < tamano; i++) {
            if (datos[i].getMatricula() == matricula)
                return datos[i];
        }
        return null;
    }

    public int contarComparacionesBusqueda(int matricula) {
        int comparaciones = 0;
        for (int i = 0; i < tamano; i++) {
            comparaciones++;
            if (datos[i].getMatricula() == matricula)
                return comparaciones;
        }
        return comparaciones;
    }

    public boolean eliminar(int matricula) {
        for (int i = 0; i < tamano; i++) {
            if (datos[i].getMatricula() == matricula) {
                for (int j = i; j < tamano - 1; j++)
                    datos[j] = datos[j + 1];
                datos[--tamano] = null;
                return true;
            }
        }
        return false;
    }

    public int getTamano() {
        return tamano;
    }

    public String listar() {
        if (tamano == 0)
            return "Vector vacio.";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tamano; i++)
            sb.append(datos[i]).append("\n");
        return sb.toString();
    }
}
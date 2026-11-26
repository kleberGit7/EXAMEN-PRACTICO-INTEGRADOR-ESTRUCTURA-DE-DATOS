package modelo;

public class OperacionHistorial {
    private String tipo;
    private Estudiante estudiante;

    public OperacionHistorial(String tipo, Estudiante estudiante) {
        this.tipo = tipo;
        this.estudiante = estudiante;
    }

    public String getTipo() {
        return tipo;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    @Override
    public String toString() {
        return "Operacion{" + tipo + " -> " + estudiante + "}";
    }
}
package modelo;

public class Estudiante {
    private int matricula;
    private String nombre;
    private String carrera;

    public Estudiante(int matricula, String nombre, String carrera) {
        if (matricula <= 0)
            throw new IllegalArgumentException("La matrícula debe ser positiva.");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre invalido.");
        if (carrera == null || carrera.trim().isEmpty())
            throw new IllegalArgumentException("Carrera invalida.");
        this.matricula = matricula;
        this.nombre = nombre.trim();
        this.carrera = carrera.trim();
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre invalido.");
        this.nombre = nombre.trim();
    }

    public void setCarrera(String carrera) {
        if (carrera == null || carrera.trim().isEmpty())
            throw new IllegalArgumentException("Carrera invalida.");
        this.carrera = carrera.trim();
    }

    @Override
    public String toString() {
        return "[" + matricula + "] " + nombre + " (" + carrera + ")";
    }
}
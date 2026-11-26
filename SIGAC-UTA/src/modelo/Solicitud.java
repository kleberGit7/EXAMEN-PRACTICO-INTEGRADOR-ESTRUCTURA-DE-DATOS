package modelo;

public class Solicitud {
    private String id;
    private String descripcion;

    public Solicitud(String id, String descripcion) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("ID de solicitud invalido.");
        if (descripcion == null || descripcion.trim().isEmpty())
            throw new IllegalArgumentException("Descripcion invalida.");
        this.id = id.trim();
        this.descripcion = descripcion.trim();
    }

    public String getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return "Solicitud{" + id + ": " + descripcion + "}";
    }
}
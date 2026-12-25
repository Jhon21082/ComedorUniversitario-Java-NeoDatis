package modelo;

public class Estudiante {
    private String codigo;
    private String nombres;
    private String carrera;
    private boolean activo;

    public Estudiante(String codigo, String nombres, String carrera, boolean activo) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.carrera = carrera;
        this.activo = activo;
    }

    public String getCodigo() { return codigo; }
    public String getNombres() { return nombres; }
    public String getCarrera() { return carrera; }
    public boolean isActivo() { return activo; }

    @Override
    public String toString() {
        return codigo + " - " + nombres + " (" + carrera + ") | Activo: " + (activo ? "Sí" : "No");
    }
}
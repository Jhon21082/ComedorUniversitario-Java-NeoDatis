package modelo;

public class Ticket {
    private int id;
    private Estudiante estudiante;
    private Menu menu;
    private String horaRegistro;

    public Ticket(int id, Estudiante estudiante, Menu menu, String horaRegistro) {
        this.id = id;
        this.estudiante = estudiante;
        this.menu = menu;
        this.horaRegistro = horaRegistro;
    }

    @Override
    public String toString() {
        return "Ticket #" + id + " | " + estudiante.getNombres() + " | " + menu.getTipo() + " | " + horaRegistro;
    }
}

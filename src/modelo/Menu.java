package modelo;

public class Menu {
    private int id;
    private String fecha;
    private String tipo; // Desayuno, Almuerzo, Cena
    private String plato;
    private int stock;

    public Menu(int id, String fecha, String tipo, String plato, int stock) {
        this.id = id;
        this.fecha = fecha;
        this.tipo = tipo;
        this.plato = plato;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getFecha() { return fecha; }
    public String getTipo() { return tipo; }
    public String getPlato() { return plato; }
    public int getStock() { return stock; }

    public void reducirStock() {
        if (this.stock > 0) this.stock--;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + fecha + " - " + tipo + ": " + plato + " (Stock: " + stock + ")";
    }
}
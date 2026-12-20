package model;

public class Cliente extends Persona {
    private String categoria; // Ej: Frecuente, Nuevo, VIP

    public Cliente(Rut rut, String nombre, String email, Direccion direccion, String categoria) {
        super(rut, nombre, email, direccion);
        this.categoria = categoria;
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String mostrarDatos() {
        return "[CLIENTE] " + super.toString() + " | Categoria: " + categoria;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}

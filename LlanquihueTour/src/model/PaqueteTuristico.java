package model;


public class PaqueteTuristico implements Registrable {
    private String codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int duracionHoras;

    public PaqueteTuristico(String codigo, String nombre, String categoria, double precio, int duracionHoras) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.duracionHoras = duracionHoras;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getDuracionHoras() { return duracionHoras; }

    @Override
    public void registrar() {
        System.out.println("Paquete turistico registrado: " + codigo + " - " + nombre);
    }

    @Override
    public String mostrarDatos() {
        return "[PAQUETE] " + codigo + " | " + nombre + " (" + categoria + ") | $" + precio + " | " + duracionHoras + " hrs";
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}

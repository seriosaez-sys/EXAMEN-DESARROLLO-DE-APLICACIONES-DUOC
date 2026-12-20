package model;


public abstract class Persona implements Registrable {
    private Rut rut;
    private String nombre;
    private String email;
    private Direccion direccion;

    public Persona(Rut rut, String nombre, String email, Direccion direccion) {
        this.rut = rut;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }

    public Rut getRut() { return rut; }
    public void setRut(Rut rut) { this.rut = rut; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }

    @Override
    public void registrar() {
        System.out.println("Registro exitoso en sistema para: " + nombre + " (" + rut + ")");
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | RUT: " + rut + " | Email: " + email + " | Direccion: " + direccion;
    }
}

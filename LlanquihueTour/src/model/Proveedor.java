package model;

public class Proveedor extends Persona {
    private String tipoServicio; // Ej: Transporte, Alojamiento

    public Proveedor(Rut rut, String nombre, String email, Direccion direccion, String tipoServicio) {
        super(rut, nombre, email, direccion);
        this.tipoServicio = tipoServicio;
    }

    public String getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(String tipoServicio) { this.tipoServicio = tipoServicio; }

    @Override
    public String mostrarDatos() {
        return "[PROVEEDOR] " + super.toString() + " | Servicio: " + tipoServicio;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}

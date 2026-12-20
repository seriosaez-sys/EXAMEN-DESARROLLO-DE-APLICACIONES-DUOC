package model;

public class GuiaTuristico extends Persona {
    private String idiomas;

    public GuiaTuristico(Rut rut, String nombre, String email, Direccion direccion, String idiomas) {
        super(rut, nombre, email, direccion);
        this.idiomas = idiomas;
    }

    public String getIdiomas() { return idiomas; }
    public void setIdiomas(String idiomas) { this.idiomas = idiomas; }

    @Override
    public String mostrarDatos() {
        return "[GUIA TURISTICO] " + super.toString() + " | Idiomas: " + idiomas;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}

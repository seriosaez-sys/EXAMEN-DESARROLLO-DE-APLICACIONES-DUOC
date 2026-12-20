package data;

import model.*;
import utils.LectorArchivos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class GestorDatos {
    private List<Registrable> registros;
    private Map<String, PaqueteTuristico> mapaPaquetes;
    private List<Reserva> reservas;

    public GestorDatos() {
        this.registros = new ArrayList<>();
        this.mapaPaquetes = new HashMap<>();
        this.reservas = new ArrayList<>();
    }

    public void inicializarDesdeArchivos(String rutaPersonas, String rutaPaquetes) {
        List<Persona> personas = LectorArchivos.cargarPersonas(rutaPersonas);
        registros.addAll(personas);

        List<PaqueteTuristico> paquetes = LectorArchivos.cargarPaquetes(rutaPaquetes);
        for (PaqueteTuristico p : paquetes) {
            registros.add(p);
            mapaPaquetes.put(p.getCodigo().toUpperCase(), p);
        }
    }

    public void agregarRegistro(Registrable r) {
        registros.add(r);
        r.registrar();
    }

    public List<Registrable> getRegistros() {
        return registros;
    }

    public PaqueteTuristico buscarPaquetePorCodigo(String codigo) {
        return mapaPaquetes.get(codigo.toUpperCase());
    }

    public List<PaqueteTuristico> filtrarPaquetesPorCategoria(String categoria) {
        List<PaqueteTuristico> resultado = new ArrayList<>();
        for (PaqueteTuristico p : mapaPaquetes.values()) {
            if (p.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public Cliente buscarClientePorRut(String rut) {
        for (Registrable r : registros) {
            if (r instanceof Cliente) {
                Cliente c = (Cliente) r;
                if (c.getRut().getNumero().equalsIgnoreCase(rut)) {
                    return c;
                }
            }
        }
        return null;
    }

    public GuiaTuristico obtenerPrimerGuiaDisponible() {
        for (Registrable r : registros) {
            if (r instanceof GuiaTuristico) {
                return (GuiaTuristico) r;
            }
        }
        return null;
    }

    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}

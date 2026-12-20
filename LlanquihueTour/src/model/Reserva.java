package model;

import java.util.ArrayList;
import java.util.List;

public class Reserva {
    private String idReserva;
    private Cliente cliente;
    private GuiaTuristico guiaAsignado;
    private List<PaqueteTuristico> paquetes;

    public Reserva(String idReserva, Cliente cliente, GuiaTuristico guiaAsignado) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.guiaAsignado = guiaAsignado;
        this.paquetes = new ArrayList<>();
    }

    public void agregarPaquete(PaqueteTuristico paquete) {
        paquetes.add(paquete);
    }

    // Sobrecarga de metodo: calcula total normal o con porcentaje de descuento
    public double calcularTotal() {
        double total = 0;
        for (PaqueteTuristico p : paquetes) {
            total += p.getPrecio();
        }
        return total;
    }

    public double calcularTotal(double porcentajeDescuento) {
        double total = calcularTotal();
        return total - (total * (porcentajeDescuento / 100.0));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RESERVA ").append(idReserva).append(" ===\n");
        sb.append("Cliente: ").append(cliente.getNombre()).append(" (").append(cliente.getRut()).append(")\n");
        sb.append("Guia asignado: ").append(guiaAsignado != null ? guiaAsignado.getNombre() : "Sin asignar").append("\n");
        sb.append("Paquetes incluidos:\n");
        for (PaqueteTuristico p : paquetes) {
            sb.append("  - ").append(p.getNombre()).append(" ($").append(p.getPrecio()).append(")\n");
        }
        sb.append("Total a pagar: $").append(calcularTotal());
        return sb.toString();
    }
}

package utils;

import exceptions.RutInvalidoException;
import model.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorArchivos {

    public static List<Persona> cargarPersonas(String rutaArchivo) {
        List<Persona> personas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(";");
                if (datos.length < 7) continue;

                String tipo = datos[0].trim().toUpperCase();
                Rut rut = new Rut(datos[1].trim());
                String nombre = datos[2].trim();
                String email = datos[3].trim();
                Direccion direccion = new Direccion(datos[4].trim(), datos[5].trim());
                String extra = datos[6].trim();

                switch (tipo) {
                    case "CLIENTE":
                        personas.add(new Cliente(rut, nombre, email, direccion, extra));
                        break;
                    case "GUIA":
                        personas.add(new GuiaTuristico(rut, nombre, email, direccion, extra));
                        break;
                    case "PROVEEDOR":
                        personas.add(new Proveedor(rut, nombre, email, direccion, extra));
                        break;
                }
            }
        } catch (IOException | RutInvalidoException e) {
            System.out.println("Error al cargar personas: " + e.getMessage());
        }
        return personas;
    }

    public static List<PaqueteTuristico> cargarPaquetes(String rutaArchivo) {
        List<PaqueteTuristico> paquetes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(";");
                if (datos.length < 5) continue;

                String codigo = datos[0].trim();
                String nombre = datos[1].trim();
                String categoria = datos[2].trim();
                double precio = Double.parseDouble(datos[3].trim());
                int duracion = Integer.parseInt(datos[4].trim());

                paquetes.add(new PaqueteTuristico(codigo, nombre, categoria, precio, duracion));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al cargar paquetes: " + e.getMessage());
        }
        return paquetes;
    }
}

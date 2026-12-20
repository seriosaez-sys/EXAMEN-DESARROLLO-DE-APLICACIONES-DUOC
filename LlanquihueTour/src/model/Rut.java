package model;

import exceptions.RutInvalidoException;


public class Rut {
    private String numero;

    public Rut(String numero) throws RutInvalidoException {
        if (!esValido(numero)) {
            throw new RutInvalidoException("RUT invalido: " + numero + ". Use formato 12345678-9 o 12345678-K.");
        }
        this.numero = numero.toUpperCase();
    }

    private boolean esValido(String rut) {
        return rut != null && rut.matches("\\d{7,8}-[0-9Kk]");
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) throws RutInvalidoException {
        if (!esValido(numero)) {
            throw new RutInvalidoException("RUT invalido: " + numero);
        }
        this.numero = numero.toUpperCase();
    }

    @Override
    public String toString() {
        return numero;
    }
}

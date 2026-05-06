package org.iesalandalus.programacion.tallermecanico.modelo.dominio;

import java.util.Objects;
import java.util.Locale;
import java.util.regex.Pattern;

public class Cliente {

    private static final String SECUENCIA_LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";

    public static final String EXPRESION_REGULAR_NOMBRE = "^[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+(?: [A-ZÁÉÍÓÚÑ][a-záéíóúñ]+)*$";
    public static final String EXPRESION_REGULAR_DNI = "^\\d{8}[A-Z]$";
    public static final String EXPRESION_REGULAR_TELEFONO = "^\\d{9}$";

    private String nombre;
    private String dni;
    private String telefono;

    public Cliente(String nombre, String dni, String telefono) {
        setNombre(nombre);
        setDni(dni);
        setTelefono(telefono);
    }

    public Cliente(Cliente cliente) {
        if (cliente == null) {
            throw new NullPointerException("No es posible copiar un cliente nulo.");
        }
        this.nombre = cliente.getNombre();
        this.dni = cliente.getDni();
        this.telefono = cliente.getTelefono();
    }

    public static Cliente get(String dni) {
        return new Cliente("Desconocido", dni, "000000000");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null) {
            throw new NullPointerException("El nombre no puede ser nulo.");
        }
        if (!Pattern.matches(EXPRESION_REGULAR_NOMBRE, nombre)) {
            throw new IllegalArgumentException("El nombre no tiene un formato válido.");
        }
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    private void setDni(String dni) {
        if (dni == null) {
            throw new NullPointerException("El DNI no puede ser nulo.");
        }
        String dniNormalizado = dni.toUpperCase(Locale.ROOT);
        if (!Pattern.matches(EXPRESION_REGULAR_DNI, dniNormalizado)) {
            throw new IllegalArgumentException("El DNI no tiene un formato válido.");
        }
        validarLetraDni(dniNormalizado);
        this.dni = dniNormalizado;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null) {
            throw new NullPointerException("El teléfono no puede ser nulo.");
        }
        if (!Pattern.matches(EXPRESION_REGULAR_TELEFONO, telefono)) {
            throw new IllegalArgumentException("El teléfono no tiene un formato válido.");
        }
        this.telefono = telefono;
    }

    private void validarLetraDni(String dni) {
        int numero = Integer.parseInt(dni.substring(0, 8));
        char letraEsperada = SECUENCIA_LETRAS_DNI.charAt(numero % 23);
        if (dni.charAt(8) != letraEsperada) {
            throw new IllegalArgumentException("La letra del DNI no es correcta.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Cliente cliente)) {
            return false;
        }
        return Objects.equals(dni, cliente.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s)", nombre, dni, telefono);
    }
}

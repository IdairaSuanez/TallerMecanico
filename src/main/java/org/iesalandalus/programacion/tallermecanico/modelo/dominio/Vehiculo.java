package org.iesalandalus.programacion.tallermecanico.modelo.dominio;

import java.util.Objects;
import java.util.regex.Pattern;

public record Vehiculo(String marca, String modelo, String matricula) {

    public static final String EXPRESION_REGULAR_MARCA =
            "^(?:[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+(?:[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+)*|[A-ZÁÉÍÓÚÑ]{2,})$";
    public static final String EXPRESION_REGULAR_MATRICULA = "^\\d{4}[B-DF-HJ-NP-TV-Z]{3}$";

    public Vehiculo {
        validarMarca(marca);
        validarModelo(modelo);
        validarMatricula(matricula);
    }

    public static Vehiculo get(String matricula) {
        return new Vehiculo("Seat", "Desconocido", matricula);
    }

    private static void validarMarca(String marca) {
        if (marca == null) {
            throw new NullPointerException("La marca no puede ser nula.");
        }
        boolean contieneSeparador = marca.contains(" ") || marca.contains("-");
        String expresionMarcaConSeparador =
                "^[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+(?:[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+)*(?:[ -][A-ZÁÉÍÓÚÑ][a-záéíóúñ]+(?:[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+)*)*$";
        boolean marcaValida = contieneSeparador
                ? Pattern.matches(expresionMarcaConSeparador, marca)
                : Pattern.matches(EXPRESION_REGULAR_MARCA, marca);
        if (!marcaValida) {
            throw new IllegalArgumentException("La marca no tiene un formato válido.");
        }
    }

    private static void validarModelo(String modelo) {
        if (modelo == null) {
            throw new NullPointerException("El modelo no puede ser nulo.");
        }
        if (modelo.isBlank()) {
            throw new IllegalArgumentException("El modelo no puede estar en blanco.");
        }
    }

    private static void validarMatricula(String matricula) {
        if (matricula == null) {
            throw new NullPointerException("La matrícula no puede ser nula.");
        }
        if (!Pattern.matches(EXPRESION_REGULAR_MATRICULA, matricula)) {
            throw new IllegalArgumentException("La matrícula no tiene un formato válido.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vehiculo vehiculo)) {
            return false;
        }
        return Objects.equals(matricula, vehiculo.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricula);
    }

    @Override
    public String toString() {
        return String.format("%s %s - %s", marca, modelo, matricula);
    }
}

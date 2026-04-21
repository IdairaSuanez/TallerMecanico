package org.iesalandalus.programacion.tallermecanico.vista;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public final class Consola {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Consola() {
    }

    public static void mostrarCabecera(String mensaje) {
        System.out.println(mensaje);
        System.out.println("-".repeat(mensaje.length()));
    }

    public static void mostrarMenu() {
        mostrarCabecera("Gestión de taller mecánico");
        for (Opcion opcion : Opcion.values()) {
            System.out.println(opcion);
        }
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(SCANNER.nextLine());
            } catch (NumberFormatException ignored) {
                System.out.println("Debes introducir un número entero válido.");
            }
        }
    }

    public static float leerReal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Float.parseFloat(SCANNER.nextLine());
            } catch (NumberFormatException ignored) {
                System.out.println("Debes introducir un número real válido.");
            }
        }
    }

    public static String leerCadena(String mensaje) {
        System.out.print(mensaje);
        return SCANNER.nextLine();
    }

    public static LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return LocalDate.parse(SCANNER.nextLine(), FORMATO_FECHA);
            } catch (DateTimeParseException ignored) {
                System.out.println("Debes introducir una fecha válida (dd/MM/yyyy).");
            }
        }
    }

    public static Opcion elegirOpcion() {
        int opcion;
        do {
            opcion = leerEntero("Elige una opción: ");
        } while (!Opcion.esValida(opcion));
        return Opcion.get(opcion);
    }
}

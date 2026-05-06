package org.iesalandalus.programacion.tallermecanico.vista;

import java.util.HashMap;
import java.util.Map;

public enum Opcion {
    SALIR(0, "Salir"),
    INSERTAR_CLIENTE(1, "Insertar cliente"),
    BUSCAR_CLIENTE(2, "Buscar cliente"),
    MODIFICAR_CLIENTE(3, "Modificar cliente"),
    BORRAR_CLIENTE(4, "Borrar cliente"),
    LISTAR_CLIENTES(5, "Listar clientes"),
    INSERTAR_VEHICULO(6, "Insertar vehículo"),
    BUSCAR_VEHICULO(7, "Buscar vehículo"),
    BORRAR_VEHICULO(8, "Borrar vehículo"),
    LISTAR_VEHICULOS(9, "Listar vehículos"),
    INSERTAR_REVISION(10, "Insertar revisión"),
    BUSCAR_REVISION(11, "Buscar revisión"),
    ANADIR_HORAS_REVISION(12, "Añadir horas a revisión"),
    ANADIR_PRECIO_MATERIAL_REVISION(13, "Añadir precio material a revisión"),
    CERRAR_REVISION(14, "Cerrar revisión"),
    BORRAR_REVISION(15, "Borrar revisión"),
    LISTAR_REVISIONES(16, "Listar revisiones"),
    LISTAR_REVISIONES_CLIENTE(17, "Listar revisiones por cliente"),
    LISTAR_REVISIONES_VEHICULO(18, "Listar revisiones por vehículo");

    private static final Map<Integer, Opcion> OPCIONES = new HashMap<>();

    static {
        for (Opcion opcion : values()) {
            OPCIONES.put(opcion.numero, opcion);
        }
    }

    private final int numero;
    private final String texto;

    Opcion(int numero, String texto) {
        this.numero = numero;
        this.texto = texto;
    }

    public static boolean esValida(int numero) {
        return OPCIONES.containsKey(numero);
    }

    public static Opcion get(int numero) {
        if (!esValida(numero)) {
            throw new IllegalArgumentException("No existe ninguna opción con ese número.");
        }
        return OPCIONES.get(numero);
    }

    @Override
    public String toString() {
        return String.format("%d.- %s", numero, texto);
    }
}

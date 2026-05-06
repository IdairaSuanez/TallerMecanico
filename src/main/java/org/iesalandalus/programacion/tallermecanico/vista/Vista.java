package org.iesalandalus.programacion.tallermecanico.vista;

import org.iesalandalus.programacion.tallermecanico.controlador.Controlador;
import org.iesalandalus.programacion.tallermecanico.modelo.dominio.Cliente;
import org.iesalandalus.programacion.tallermecanico.modelo.dominio.Revision;
import org.iesalandalus.programacion.tallermecanico.modelo.dominio.Vehiculo;

import java.time.LocalDate;

public class Vista {

    private Controlador controlador;

    public void setControlador(Controlador controlador) {
        if (controlador == null) {
            throw new NullPointerException("El controlador no puede ser nulo.");
        }
        this.controlador = controlador;
    }

    public void comenzar() {
        Opcion opcion;
        do {
            Consola.mostrarMenu();
            opcion = Consola.elegirOpcion();
            ejecutar(opcion);
        } while (opcion != Opcion.SALIR);
    }

    public void terminar() {
        System.out.println("¡Hasta pronto!");
    }

    private void ejecutar(Opcion opcion) {
        try {
            switch (opcion) {
                case INSERTAR_CLIENTE -> insertarCliente();
                case INSERTAR_VEHICULO -> insertarVehiculo();
                case INSERTAR_REVISION -> insertarRevision();
                case BUSCAR_CLIENTE -> buscarCliente();
                case BUSCAR_VEHICULO -> buscarVehiculo();
                case BUSCAR_REVISION -> buscarRevision();
                case MODIFICAR_CLIENTE -> modificarCliente();
                case ANADIR_HORAS_REVISION -> anadirHoras();
                case ANADIR_PRECIO_MATERIAL_REVISION -> anadirPrecioMaterial();
                case CERRAR_REVISION -> cerrarRevision();
                case BORRAR_CLIENTE -> borrarCliente();
                case BORRAR_VEHICULO -> borrarVehiculo();
                case BORRAR_REVISION -> borrarRevision();
                case LISTAR_CLIENTES -> listarClientes();
                case LISTAR_VEHICULOS -> listarVehiculos();
                case LISTAR_REVISIONES -> listarRevisiones();
                case LISTAR_REVISIONES_CLIENTE -> listarRevisionesCliente();
                case LISTAR_REVISIONES_VEHICULO -> listarRevisionesVehiculo();
                case SALIR -> salir();
            }
        } catch (Exception e) {
            System.out.printf("ERROR: %s%n", e.getMessage());
        }
    }

    private void insertarCliente() throws Exception {
        Consola.mostrarCabecera("Insertar cliente");
        controlador.insertar(leerClienteCompleto());
    }

    private void insertarVehiculo() throws Exception {
        Consola.mostrarCabecera("Insertar vehículo");
        controlador.insertar(leerVehiculoCompleto());
    }

    private void insertarRevision() throws Exception {
        Consola.mostrarCabecera("Insertar revisión");
        controlador.insertar(new Revision(leerClientePorDni(), leerVehiculoPorMatricula(), leerFecha("Fecha de inicio")));
    }

    private void buscarCliente() {
        Consola.mostrarCabecera("Buscar cliente");
        System.out.println(controlador.buscar(leerClientePorDni()));
    }

    private void buscarVehiculo() {
        Consola.mostrarCabecera("Buscar vehículo");
        System.out.println(controlador.buscar(leerVehiculoPorMatricula()));
    }

    private void buscarRevision() {
        Consola.mostrarCabecera("Buscar revisión");
        System.out.println(controlador.buscar(leerRevisionPorClave()));
    }

    private void modificarCliente() throws Exception {
        Consola.mostrarCabecera("Modificar cliente");
        Cliente cliente = leerClientePorDni();
        String nombre = Consola.leerCadena("Nuevo nombre (vacío para no cambiar): ");
        String telefono = Consola.leerCadena("Nuevo teléfono (vacío para no cambiar): ");
        System.out.println(controlador.modificar(cliente, nombre, telefono));
    }

    private void anadirHoras() throws Exception {
        Consola.mostrarCabecera("Añadir horas a revisión");
        Revision revision = leerRevisionPorClave();
        int horas = Consola.leerEntero("Horas a añadir: ");
        System.out.println(controlador.anadirHoras(revision, horas));
    }

    private void anadirPrecioMaterial() throws Exception {
        Consola.mostrarCabecera("Añadir precio material a revisión");
        Revision revision = leerRevisionPorClave();
        float precio = Consola.leerReal("Precio de material a añadir: ");
        System.out.println(controlador.anadirPrecioMaterial(revision, precio));
    }

    private void cerrarRevision() throws Exception {
        Consola.mostrarCabecera("Cerrar revisión");
        Revision revision = leerRevisionPorClave();
        LocalDate fechaFin = leerFecha("Fecha de fin");
        System.out.println(controlador.cerrar(revision, fechaFin));
    }

    private void borrarCliente() throws Exception {
        Consola.mostrarCabecera("Borrar cliente");
        controlador.borrar(leerClientePorDni());
    }

    private void borrarVehiculo() throws Exception {
        Consola.mostrarCabecera("Borrar vehículo");
        controlador.borrar(leerVehiculoPorMatricula());
    }

    private void borrarRevision() throws Exception {
        Consola.mostrarCabecera("Borrar revisión");
        controlador.borrar(leerRevisionPorClave());
    }

    private void listarClientes() {
        Consola.mostrarCabecera("Listado de clientes");
        for (Cliente cliente : controlador.getClientes()) {
            System.out.println(cliente);
        }
    }

    private void listarVehiculos() {
        Consola.mostrarCabecera("Listado de vehículos");
        for (Vehiculo vehiculo : controlador.getVehiculos()) {
            System.out.println(vehiculo);
        }
    }

    private void listarRevisiones() {
        Consola.mostrarCabecera("Listado de revisiones");
        for (Revision revision : controlador.getRevisiones()) {
            System.out.println(revision);
        }
    }

    private void listarRevisionesCliente() {
        Consola.mostrarCabecera("Listado de revisiones por cliente");
        for (Revision revision : controlador.getRevisiones(leerClientePorDni())) {
            System.out.println(revision);
        }
    }

    private void listarRevisionesVehiculo() {
        Consola.mostrarCabecera("Listado de revisiones por vehículo");
        for (Revision revision : controlador.getRevisiones(leerVehiculoPorMatricula())) {
            System.out.println(revision);
        }
    }

    private void salir() {
        controlador.terminar();
    }

    private Cliente leerClienteCompleto() {
        String nombre = Consola.leerCadena("Nombre: ");
        String dni = Consola.leerCadena("DNI (8 dígitos + letra): ");
        String telefono = Consola.leerCadena("Teléfono: ");
        return new Cliente(nombre, dni, telefono);
    }

    private Cliente leerClientePorDni() {
        String dni = Consola.leerCadena("DNI (8 dígitos + letra): ");
        return Cliente.get(dni);
    }

    private Vehiculo leerVehiculoCompleto() {
        String marca = Consola.leerCadena("Marca: ");
        String modelo = Consola.leerCadena("Modelo: ");
        String matricula = Consola.leerCadena("Matrícula: ");
        return new Vehiculo(marca, modelo, matricula);
    }

    private Vehiculo leerVehiculoPorMatricula() {
        String matricula = Consola.leerCadena("Matrícula: ");
        return Vehiculo.get(matricula);
    }

    private Revision leerRevisionPorClave() {
        Cliente cliente = leerClientePorDni();
        Vehiculo vehiculo = leerVehiculoPorMatricula();
        LocalDate fechaInicio = leerFecha("Fecha de inicio");
        return new Revision(cliente, vehiculo, fechaInicio);
    }

    private LocalDate leerFecha(String campo) {
        return Consola.leerFecha(campo + " (dd/MM/yyyy): ");
    }
}

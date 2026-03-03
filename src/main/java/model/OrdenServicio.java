package model;

import java.util.ArrayList;

public class OrdenServicio {

    private Bicicleta bicicleta;
    private String descripcion;
    private String estado;
    private Mecanico mecanico;
    private ArrayList<Tarea> tareas;
    private ArrayList<Repuesto> repuestos;

    public OrdenServicio(Bicicleta bicicleta, String descripcion) {
        this.bicicleta = bicicleta;
        this.descripcion = descripcion;
        this.estado = "Recibida";
        this.tareas = new ArrayList<>();
        this.repuestos = new ArrayList<>();
    }

    public void asignarMecanico(Mecanico m) {
        this.mecanico = m;
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
    }

    public void agregarTarea(Tarea t) {
        tareas.add(t);
    }

    public void agregarRepuesto(Repuesto r) {
        repuestos.add(r);
    }

    public double calcularTotal() {
        double total = 0;

        for (Tarea t : tareas)
            total += t.getCosto();

        for (Repuesto r : repuestos)
            total += r.calcularCosto();

        return total;
    }

    @Override
    public String toString() {
        return "Orden Servicio\n" +
                "Bicicleta: " + bicicleta +
                "\nDescripción: " + descripcion +
                "\nEstado: " + estado +
                "\nMecánico: " + (mecanico != null ? mecanico.getNombre() : "No asignado") +
                "\nTotal: $" + calcularTotal();
    }
}
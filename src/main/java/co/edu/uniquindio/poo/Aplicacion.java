package co.edu.uniquindio.poo;

import model.Bicicleta;
import model.Tarea;

import javax.swing.*;


import javax.swing.JOptionPane;
import model.*;

public class Aplicacion {

        public static void main(String[] args) {

            Cliente cliente = null;
            Bicicleta bicicleta = null;
            OrdenServicio orden = null;

            int opcion;

            do {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(
                        "----- TALLER DE BICICLETAS -----\n" +
                                "1. Registrar Cliente\n" +
                                "2. Registrar Bicicleta\n" +
                                "3. Crear Orden\n" +
                                "4. Asignar Mecánico\n" +
                                "5. Agregar Tarea\n" +
                                "6. Agregar Repuesto\n" +
                                "7. Cambiar Estado\n" +
                                "8. Ver Orden\n" +
                                "9. Calcular Total\n" +
                                "0. Salir"));

                switch (opcion) {

                    case 1:
                        cliente = new Cliente(
                                JOptionPane.showInputDialog("Nombre cliente:"),
                                JOptionPane.showInputDialog("Teléfono:")
                        );
                        break;

                    case 2:
                        bicicleta = new Bicicleta(
                                JOptionPane.showInputDialog("Marca:"),
                                JOptionPane.showInputDialog("Modelo:"),
                                JOptionPane.showInputDialog("Serie:")
                        );
                        if (cliente != null)
                            cliente.agregarBicicleta(bicicleta);
                        break;

                    case 3:
                        orden = new OrdenServicio(
                                bicicleta,
                                JOptionPane.showInputDialog("Descripción del problema:")
                        );
                        break;

                    case 4:
                        orden.asignarMecanico(new Mecanico(
                                JOptionPane.showInputDialog("Nombre mecánico:"),
                                JOptionPane.showInputDialog("Especialidad:")
                        ));
                        break;

                    case 5:
                        orden.agregarTarea(new Tarea(
                                JOptionPane.showInputDialog("Descripción tarea:"),
                                Double.parseDouble(JOptionPane.showInputDialog("Costo:"))
                        ));
                        break;

                    case 6:
                        orden.agregarRepuesto(new Repuesto(
                                JOptionPane.showInputDialog("Nombre repuesto:"),
                                Integer.parseInt(JOptionPane.showInputDialog("Cantidad:")),
                                Double.parseDouble(JOptionPane.showInputDialog("Costo unitario:"))
                        ));
                        break;

                    case 7:
                        orden.cambiarEstado(JOptionPane.showInputDialog("Nuevo estado:"));
                        break;

                    case 8:
                        JOptionPane.showMessageDialog(null, orden);
                        break;

                    case 9:
                        JOptionPane.showMessageDialog(null,
                                "Total: $" + orden.calcularTotal());
                        break;
                }

            } while (opcion != 0);
        }
    }
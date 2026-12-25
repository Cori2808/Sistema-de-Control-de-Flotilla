/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;

import javax.swing.JOptionPane;

import model.Respuesta;
import model.Solicitud;
import model.Vehiculo;
import view.VehiculoView;

/**
 * Controlador: comunica la vista de vehículos con el servidor.
 */
public class VehiculoController {

    private final VehiculoView vista;
    private final ClienteSocket cliente;

    public VehiculoController(VehiculoView vista, ClienteSocket cliente) {
        this.vista = vista;
        this.cliente = cliente;

        vista.getBtnNuevo().addActionListener(e -> limpiar());
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnRefrescar().addActionListener(e -> refrescar());

        refrescar();
    }

    private void limpiar() {
        vista.getTxtId().setText("");
        vista.getTxtPlaca().setText("");
        vista.getTxtMarca().setText("");
        vista.getTxtModelo().setText("");
        vista.getTxtKilometraje().setText("");
        vista.getTxtPlaca().requestFocus();
    }

    private void guardar() {

        int kilometraje;
        try {
            kilometraje = Integer.parseInt(vista.getTxtKilometraje().getText().trim());
        } catch (NumberFormatException ex) {
            vista.mostrarMensaje("El kilometraje debe ser un número entero.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Vehiculo vehiculo = new Vehiculo(
                vista.getTxtPlaca().getText().trim(),
                vista.getTxtMarca().getText().trim(),
                vista.getTxtModelo().getText().trim(),
                kilometraje);

        try {
            vehiculo.validar();
        } catch (IllegalArgumentException ex) {
            vista.mostrarMensaje(ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Respuesta respuesta = cliente.enviar(Solicitud.VEHICULO_REGISTRAR, vehiculo);

        if (respuesta.isExito()) {
            vista.mostrarMensaje(respuesta.getMensaje(), "Información", JOptionPane.INFORMATION_MESSAGE);
            limpiar();
            refrescar();
        } else {
            vista.mostrarMensaje(respuesta.getMensaje(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    private void refrescar() {

        Respuesta respuesta = cliente.enviar(Solicitud.VEHICULO_LISTAR, null);

        if (!respuesta.isExito()) {
            vista.mostrarMensaje(respuesta.getMensaje(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        vista.getModeloTabla().setRowCount(0);
        for (Vehiculo v : (List<Vehiculo>) respuesta.getDatos()) {
            vista.getModeloTabla().addRow(new Object[]{
                v.getId_vehiculo(), v.getPlaca(), v.getMarca(), v.getModelo(), v.getKilometraje()
            });
        }
    }

}

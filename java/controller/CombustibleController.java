/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import javax.swing.JOptionPane;

import model.ConsumoCombustible;
import model.Respuesta;
import model.Solicitud;
import model.Vehiculo;
import view.CombustibleView;

/**
 * Controlador: comunica la vista de consumo de combustible con el servidor.
 */
public class CombustibleController {

    private final CombustibleView vista;
    private final ClienteSocket cliente;

    public CombustibleController(CombustibleView vista, ClienteSocket cliente) {
        this.vista = vista;
        this.cliente = cliente;

        vista.getBtnNuevo().addActionListener(e -> limpiar());
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnConsultar().addActionListener(e -> consultar());
        vista.getBtnRefrescar().addActionListener(e -> cargarVehiculos());
        vista.getCmbVehiculo().addActionListener(e -> consultar());

        cargarVehiculos();
    }

    private void limpiar() {
        vista.getTxtFecha().setText(LocalDate.now().toString());
        vista.getTxtLitros().setText("");
        vista.getTxtCosto().setText("");
        vista.getTxtLitros().requestFocus();
    }

    @SuppressWarnings("unchecked")
    private void cargarVehiculos() {

        Respuesta respuesta = cliente.enviar(Solicitud.VEHICULO_LISTAR, null);

        if (!respuesta.isExito()) {
            vista.mostrarMensaje(respuesta.getMensaje(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        vista.getCmbVehiculo().removeAllItems();
        for (Vehiculo v : (List<Vehiculo>) respuesta.getDatos()) {
            vista.getCmbVehiculo().addItem(v);
        }
    }

    private void guardar() {

        Vehiculo vehiculo = (Vehiculo) vista.getCmbVehiculo().getSelectedItem();

        LocalDate fecha;
        double litros;
        double costo;
        try {
            fecha = LocalDate.parse(vista.getTxtFecha().getText().trim());
        } catch (DateTimeParseException ex) {
            vista.mostrarMensaje("La fecha debe tener el formato AAAA-MM-DD.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            litros = Double.parseDouble(vista.getTxtLitros().getText().trim());
            costo = Double.parseDouble(vista.getTxtCosto().getText().trim());
        } catch (NumberFormatException ex) {
            vista.mostrarMensaje("Los litros y el costo deben ser números válidos.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ConsumoCombustible consumo = new ConsumoCombustible(vehiculo, fecha, litros, costo);

        try {
            consumo.validar();
        } catch (IllegalArgumentException ex) {
            vista.mostrarMensaje(ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Respuesta respuesta = cliente.enviar(Solicitud.COMBUSTIBLE_REGISTRAR, consumo);

        if (respuesta.isExito()) {
            vista.mostrarMensaje(respuesta.getMensaje(), "Información", JOptionPane.INFORMATION_MESSAGE);
            limpiar();
            consultar();
        } else {
            vista.mostrarMensaje(respuesta.getMensaje(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    private void consultar() {

        Vehiculo vehiculo = (Vehiculo) vista.getCmbVehiculo().getSelectedItem();
        vista.getModeloTabla().setRowCount(0);

        if (vehiculo == null) {
            return;
        }

        Respuesta respuesta = cliente.enviar(Solicitud.COMBUSTIBLE_LISTAR, vehiculo.getId_vehiculo());

        if (!respuesta.isExito()) {
            vista.mostrarMensaje(respuesta.getMensaje(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (ConsumoCombustible c : (List<ConsumoCombustible>) respuesta.getDatos()) {
            vista.getModeloTabla().addRow(new Object[]{
                c.getId_consumo(), c.getVehiculo().getPlaca(), c.getFecha(), c.getLitros(), c.getCosto()
            });
        }
    }

}

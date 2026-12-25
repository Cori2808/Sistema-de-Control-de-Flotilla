/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import dao.CombustibleDAO;
import dao.MantenimientoDAO;
import dao.VehiculoDAO;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.SQLException;

import model.ConsumoCombustible;
import model.Mantenimiento;
import model.Respuesta;
import model.Solicitud;
import model.Vehiculo;

/**
 * Atiende una solicitud de un cliente: la procesa (usando los DAO / MySQL) y devuelve la respuesta.
 */
public class ManejadorCliente implements Runnable {

    private final Socket socket;
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final MantenimientoDAO mantenimientoDAO = new MantenimientoDAO();
    private final CombustibleDAO combustibleDAO = new CombustibleDAO();

    public ManejadorCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.flush();
            Respuesta respuesta;

            try {
                Solicitud solicitud = (Solicitud) in.readObject();
                System.out.println("Solicitud recibida: " + solicitud.getOperacion());
                respuesta = procesar(solicitud);

            } catch (IllegalArgumentException ex) {
                respuesta = Respuesta.error(ex.getMessage());
            } catch (SQLException ex) {
                System.out.println("Error de base de datos: " + ex.getMessage());
                respuesta = Respuesta.error("Error de base de datos: " + ex.getMessage());
            } catch (ClassNotFoundException | ClassCastException ex) {
                respuesta = Respuesta.error("Solicitud inválida: " + ex.getMessage());
            }

            out.writeObject(respuesta);
            out.flush();

        } catch (IOException ex) {
            System.out.println("Error de comunicación con el cliente: " + ex.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException ex) {
                // se ignora al cerrar
            }
        }
    }

    private Respuesta procesar(Solicitud solicitud) throws SQLException {

        switch (solicitud.getOperacion()) {

            case Solicitud.VEHICULO_REGISTRAR: {
                Vehiculo v = (Vehiculo) solicitud.getDatos();
                v.validar();
                v.setPlaca(v.getPlaca().trim());
                if (vehiculoDAO.existePlaca(v.getPlaca())) {
                    throw new IllegalArgumentException("Ya existe un vehículo con la placa " + v.getPlaca() + ".");
                }
                vehiculoDAO.insertar(v);
                return Respuesta.ok("Vehículo registrado con ID " + v.getId_vehiculo() + ".", v);
            }

            case Solicitud.VEHICULO_LISTAR:
                return Respuesta.ok("OK", new java.util.ArrayList<>(vehiculoDAO.listarTodos()));

            case Solicitud.MANTENIMIENTO_REGISTRAR: {
                Mantenimiento m = (Mantenimiento) solicitud.getDatos();
                m.validar();
                mantenimientoDAO.insertar(m);
                return Respuesta.ok("Mantenimiento registrado con ID " + m.getId_mantenimiento() + ".", m);
            }

            case Solicitud.MANTENIMIENTO_LISTAR: {
                int idVehiculo = (Integer) solicitud.getDatos();
                return Respuesta.ok("OK", new java.util.ArrayList<>(mantenimientoDAO.listarPorVehiculo(idVehiculo)));
            }

            case Solicitud.COMBUSTIBLE_REGISTRAR: {
                ConsumoCombustible c = (ConsumoCombustible) solicitud.getDatos();
                c.validar();
                combustibleDAO.insertar(c);
                return Respuesta.ok("Consumo de combustible registrado con ID " + c.getId_consumo() + ".", c);
            }

            case Solicitud.COMBUSTIBLE_LISTAR: {
                int idVehiculo = (Integer) solicitud.getDatos();
                return Respuesta.ok("OK", new java.util.ArrayList<>(combustibleDAO.listarPorVehiculo(idVehiculo)));
            }

            default:
                return Respuesta.error("Operación desconocida: " + solicitud.getOperacion());
        }
    }

}

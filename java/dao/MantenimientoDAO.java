/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import db.ConexionBD;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import model.Mantenimiento;

public class MantenimientoDAO {

    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();

    public void insertar(Mantenimiento mantenimiento) throws SQLException {

        String sql = "INSERT INTO mantenimiento (vehiculo_id, tipo, fecha, kilometraje) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, mantenimiento.getVehiculo().getId_vehiculo());
            ps.setString(2, mantenimiento.getTipo());
            ps.setDate(3, Date.valueOf(mantenimiento.getFecha()));
            ps.setInt(4, mantenimiento.getKilometraje());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    mantenimiento.setId_mantenimiento(rs.getInt(1));
                }
            }
        }
    }

    public List<Mantenimiento> listarPorVehiculo(int id_vehiculo) throws SQLException {

        String sql = "SELECT m.id AS id_mantenimiento, m.tipo, m.fecha, m.kilometraje AS km_mantenimiento, "
                   + "v.id AS id_vehiculo, v.placa, v.marca, v.modelo, v.kilometraje AS km_vehiculo "
                   + "FROM mantenimiento m "
                   + "INNER JOIN vehiculo v ON m.vehiculo_id = v.id "
                   + "WHERE m.vehiculo_id = ? "
                   + "ORDER BY m.fecha DESC, m.id DESC";
        List<Mantenimiento> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id_vehiculo);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearMantenimiento(rs));
                }
            }
        }

        return lista;
    }

    public Mantenimiento mapearMantenimiento(ResultSet rs) throws SQLException {
        Mantenimiento m = new Mantenimiento();
        m.setId_mantenimiento(rs.getInt("id_mantenimiento"));
        m.setTipo(rs.getString("tipo"));
        Date fecha = rs.getDate("fecha");
        if (fecha != null) {
            m.setFecha(fecha.toLocalDate());
        }
        m.setKilometraje(rs.getInt("km_mantenimiento"));
        m.setVehiculo(vehiculoDAO.mapearVehiculo(rs));
        return m;
    }

}

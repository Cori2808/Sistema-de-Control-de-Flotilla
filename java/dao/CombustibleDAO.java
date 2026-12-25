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

import model.ConsumoCombustible;

public class CombustibleDAO {

    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();

    public void insertar(ConsumoCombustible consumo) throws SQLException {

        String sql = "INSERT INTO combustible (vehiculo_id, fecha, litros, costo) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, consumo.getVehiculo().getId_vehiculo());
            ps.setDate(2, Date.valueOf(consumo.getFecha()));
            ps.setDouble(3, consumo.getLitros());
            ps.setDouble(4, consumo.getCosto());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    consumo.setId_consumo(rs.getInt(1));
                }
            }
        }
    }

    public List<ConsumoCombustible> listarPorVehiculo(int id_vehiculo) throws SQLException {

        String sql = "SELECT c.id AS id_consumo, c.fecha, c.litros, c.costo, "
                   + "v.id AS id_vehiculo, v.placa, v.marca, v.modelo, v.kilometraje AS km_vehiculo "
                   + "FROM combustible c "
                   + "INNER JOIN vehiculo v ON c.vehiculo_id = v.id "
                   + "WHERE c.vehiculo_id = ? "
                   + "ORDER BY c.fecha DESC, c.id DESC";
        List<ConsumoCombustible> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id_vehiculo);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearConsumo(rs));
                }
            }
        }

        return lista;
    }

    public ConsumoCombustible mapearConsumo(ResultSet rs) throws SQLException {
        ConsumoCombustible c = new ConsumoCombustible();
        c.setId_consumo(rs.getInt("id_consumo"));
        Date fecha = rs.getDate("fecha");
        if (fecha != null) {
            c.setFecha(fecha.toLocalDate());
        }
        c.setLitros(rs.getDouble("litros"));
        c.setCosto(rs.getDouble("costo"));
        c.setVehiculo(vehiculoDAO.mapearVehiculo(rs));
        return c;
    }

}

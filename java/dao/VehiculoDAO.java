/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import db.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import model.Vehiculo;

public class VehiculoDAO {

    public void insertar(Vehiculo vehiculo) throws SQLException {

        String sql = "INSERT INTO vehiculo (placa, marca, modelo, kilometraje) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, vehiculo.getPlaca());
            ps.setString(2, vehiculo.getMarca());
            ps.setString(3, vehiculo.getModelo());
            ps.setInt(4, vehiculo.getKilometraje());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    vehiculo.setId_vehiculo(rs.getInt(1));
                }
            }
        }
    }

    public boolean existePlaca(String placa) throws SQLException {

        String sql = "SELECT COUNT(*) FROM vehiculo WHERE placa = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, placa);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public List<Vehiculo> listarTodos() throws SQLException {

        String sql = "SELECT id AS id_vehiculo, placa, marca, modelo, kilometraje AS km_vehiculo "
                   + "FROM vehiculo ORDER BY placa";
        List<Vehiculo> vehiculos = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                vehiculos.add(mapearVehiculo(rs));
            }
        }

        return vehiculos;
    }

    // Se usa también en los JOIN de MantenimientoDAO y CombustibleDAO
    public Vehiculo mapearVehiculo(ResultSet rs) throws SQLException {
        Vehiculo v = new Vehiculo();
        v.setId_vehiculo(rs.getInt("id_vehiculo"));
        v.setPlaca(rs.getString("placa"));
        v.setMarca(rs.getString("marca"));
        v.setModelo(rs.getString("modelo"));
        v.setKilometraje(rs.getInt("km_vehiculo"));
        return v;
    }

}

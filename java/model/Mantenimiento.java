/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Clase de dominio: Mantenimiento realizado a un vehículo.
 */
public class Mantenimiento implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id_mantenimiento;
    private Vehiculo vehiculo;
    private String tipo;
    private LocalDate fecha;
    private int kilometraje;

    public Mantenimiento() {
    }

    public Mantenimiento(Integer id_mantenimiento, Vehiculo vehiculo, String tipo, LocalDate fecha, int kilometraje) {
        this.id_mantenimiento = id_mantenimiento;
        this.vehiculo = vehiculo;
        this.tipo = tipo;
        this.fecha = fecha;
        this.kilometraje = kilometraje;
    }

    public Mantenimiento(Vehiculo vehiculo, String tipo, LocalDate fecha, int kilometraje) {
        this(null, vehiculo, tipo, fecha, kilometraje);
    }

    public Integer getId_mantenimiento() {
        return id_mantenimiento;
    }

    public void setId_mantenimiento(Integer id_mantenimiento) {
        this.id_mantenimiento = id_mantenimiento;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    /**
     * Lógica de negocio: valida los datos del mantenimiento.
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public void validar() {
        if (vehiculo == null || vehiculo.getId_vehiculo() == null) {
            throw new IllegalArgumentException("Debe seleccionar un vehículo.");
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de mantenimiento es obligatorio.");
        }
        if (tipo.trim().length() > 50) {
            throw new IllegalArgumentException("El tipo no puede superar 50 caracteres.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        if (kilometraje < 0) {
            throw new IllegalArgumentException("El kilometraje no puede ser negativo.");
        }
    }

    @Override
    public String toString() {
        return tipo + " (" + fecha + ")";
    }
}

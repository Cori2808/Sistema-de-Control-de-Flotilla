/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Clase de dominio: Carga de combustible de un vehículo.
 */
public class ConsumoCombustible implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id_consumo;
    private Vehiculo vehiculo;
    private LocalDate fecha;
    private double litros;
    private double costo;

    public ConsumoCombustible() {
    }

    public ConsumoCombustible(Integer id_consumo, Vehiculo vehiculo, LocalDate fecha, double litros, double costo) {
        this.id_consumo = id_consumo;
        this.vehiculo = vehiculo;
        this.fecha = fecha;
        this.litros = litros;
        this.costo = costo;
    }

    public ConsumoCombustible(Vehiculo vehiculo, LocalDate fecha, double litros, double costo) {
        this(null, vehiculo, fecha, litros, costo);
    }

    public Integer getId_consumo() {
        return id_consumo;
    }

    public void setId_consumo(Integer id_consumo) {
        this.id_consumo = id_consumo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getLitros() {
        return litros;
    }

    public void setLitros(double litros) {
        this.litros = litros;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    /**
     * Lógica de negocio: valida los datos de la carga de combustible.
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public void validar() {
        if (vehiculo == null || vehiculo.getId_vehiculo() == null) {
            throw new IllegalArgumentException("Debe seleccionar un vehículo.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        if (litros <= 0) {
            throw new IllegalArgumentException("Los litros deben ser mayores que cero.");
        }
        if (costo <= 0) {
            throw new IllegalArgumentException("El costo total debe ser mayor que cero.");
        }
    }

    @Override
    public String toString() {
        return fecha + " - " + litros + " L";
    }
}

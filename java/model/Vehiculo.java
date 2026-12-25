/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 * Clase de dominio: Vehículo de la flotilla.
 */
public class Vehiculo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id_vehiculo;
    private String placa;
    private String marca;
    private String modelo;
    private int kilometraje;

    public Vehiculo() {
    }

    public Vehiculo(Integer id_vehiculo, String placa, String marca, String modelo, int kilometraje) {
        this.id_vehiculo = id_vehiculo;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.kilometraje = kilometraje;
    }

    public Vehiculo(String placa, String marca, String modelo, int kilometraje) {
        this(null, placa, marca, modelo, kilometraje);
    }

    public Integer getId_vehiculo() {
        return id_vehiculo;
    }

    public void setId_vehiculo(Integer id_vehiculo) {
        this.id_vehiculo = id_vehiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    /**
     * Lógica de negocio: valida los datos del vehículo.
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public void validar() {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("La placa es obligatoria.");
        }
        if (placa.trim().length() > 20) {
            throw new IllegalArgumentException("La placa no puede superar 20 caracteres.");
        }
        if (marca != null && marca.length() > 50) {
            throw new IllegalArgumentException("La marca no puede superar 50 caracteres.");
        }
        if (modelo != null && modelo.length() > 50) {
            throw new IllegalArgumentException("El modelo no puede superar 50 caracteres.");
        }
        if (kilometraje < 0) {
            throw new IllegalArgumentException("El kilometraje no puede ser negativo.");
        }
    }

    @Override
    public String toString() {
        return placa + " - " + (marca != null ? marca : "") + " " + (modelo != null ? modelo : "");
    }
}

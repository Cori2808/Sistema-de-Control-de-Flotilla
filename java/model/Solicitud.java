/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 * Mensaje que el cliente envía al servidor (objeto serializable).
 */
public class Solicitud implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String VEHICULO_REGISTRAR = "VEHICULO_REGISTRAR";
    public static final String VEHICULO_LISTAR = "VEHICULO_LISTAR";
    public static final String MANTENIMIENTO_REGISTRAR = "MANTENIMIENTO_REGISTRAR";
    public static final String MANTENIMIENTO_LISTAR = "MANTENIMIENTO_LISTAR";   // datos: Integer idVehiculo
    public static final String COMBUSTIBLE_REGISTRAR = "COMBUSTIBLE_REGISTRAR";
    public static final String COMBUSTIBLE_LISTAR = "COMBUSTIBLE_LISTAR";       // datos: Integer idVehiculo

    private final String operacion;
    private final Object datos;

    public Solicitud(String operacion, Object datos) {
        this.operacion = operacion;
        this.datos = datos;
    }

    public String getOperacion() {
        return operacion;
    }

    public Object getDatos() {
        return datos;
    }
}

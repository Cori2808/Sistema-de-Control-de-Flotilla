/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.fidelitas.caso2.flotilla;

import server.ServidorTCP;

/**
 * Punto de entrada del SERVIDOR. Ejecutar primero.
 */
public class FlotillaServidor {

    public static void main(String[] args) {
        new ServidorTCP().iniciar();
    }
}

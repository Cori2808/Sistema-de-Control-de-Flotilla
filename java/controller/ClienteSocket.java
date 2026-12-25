/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

import model.Respuesta;
import model.Solicitud;

/**
 * Cliente TCP: envía una solicitud al servidor y recibe la respuesta.
 */
public class ClienteSocket {

    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;
    private static final int TIMEOUT_MS = 10000;

    public Respuesta enviar(String operacion, Object datos) {

        try (Socket socket = new Socket()) {

            socket.connect(new InetSocketAddress(HOST, PUERTO), 3000);
            socket.setSoTimeout(TIMEOUT_MS);

            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            out.writeObject(new Solicitud(operacion, datos));
            out.flush();

            return (Respuesta) in.readObject();

        } catch (IOException ex) {
            return Respuesta.error("No se pudo comunicar con el servidor (" + HOST + ":" + PUERTO + "): " + ex.getMessage());
        } catch (ClassNotFoundException | ClassCastException ex) {
            return Respuesta.error("Respuesta inválida del servidor: " + ex.getMessage());
        }
    }

}

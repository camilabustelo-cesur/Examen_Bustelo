package Ejercicio3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.rmi.ServerError;
import java.util.Scanner;

public class ClienteUDP {

    public static void main(String[] args) {

        final String HOST = "localhost";
        final int PUERTO = 7300;

        try (
                DatagramSocket socket = new DatagramSocket();
                Scanner teclado = new Scanner(System.in);
                ) {
            socket.setSoTimeout(5000);

            System.out.println("Cliente de votación UDP. Servidor en " + HOST + ":" + PUERTO);
            System.out.println("Opciones: JAVA | PYTHON | C++");
            String comando = "";
            while (!comando.equalsIgnoreCase("salir")) {
            comando = teclado.nextLine().trim().toUpperCase();

            if (comando.equals("salir")) {
                return;
            }

            byte[] datos = comando.getBytes();

            DatagramPacket peticion = new DatagramPacket(datos, datos.length,
            InetAddress.getByName(HOST), PUERTO);

            socket.send(peticion);

            System.out.println("Voto: " + comando);

            byte[] buffer = new byte[1024];
            DatagramPacket respuesta = new DatagramPacket(buffer, buffer.length);

            try {
                socket.receive(respuesta);
                String respuestaServidor = new String(respuesta.getData(), 0, respuesta.getLength());
                System.out.println(respuestaServidor);
            } catch (IOException e) {
                System.err.println("No se recibió respuesta del servidor en el tiempo esperado.");;
            }}
        } catch (SocketException e) {
            System.out.println(
                    "Error: Paquete UDP perdido o servidor inalcanzable");

        } catch (IOException e) {
            System.out.println(
                    "Error: Paquete UDP perdido o servidor inalcanzable");

        }

    }


}

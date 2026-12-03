package Ejercicio3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.HashMap;
import java.util.Map;

public class ServidorUDP {
    public static void main(String[] args){
        final int PUERTO = 7300;
        Map<String, Integer> comandos = new HashMap<>();
        comandos.put("JAVA", 0);
        comandos.put("PYTHON", 0);
        comandos.put("C++", 0);
        try (DatagramSocket socket = new DatagramSocket(PUERTO)){
            System.out.println("Servidor UDP escuchando en el puerto " + PUERTO);

            while(true){
                byte [] buffer = new byte[1024];
                DatagramPacket peticion = new DatagramPacket(buffer, buffer.length);
                socket.receive(peticion);
                String comando = new String(peticion.getData(), 0, peticion.getLength()).trim().toUpperCase();

                System.out.println("Comando recibido: " + comando);
                String respuesta;

                switch (comando){
                    case "JAVA":
                        comandos.put("JAVA", comandos.get("JAVA") + 1);
                        respuesta = "Voto: Java" + " Totales: -> Java: " + comandos.get("JAVA")+", Python: " + comandos.get("PYTHON") + ", C++: " + comandos.get("C++");
                        break;
                    case "PYTHON":
                        comandos.put("PYTHON", comandos.get("PYTHON") + 1);
                        respuesta = "Voto: Python" + " Totales: -> Java: " + comandos.get("JAVA")+", Python: " + comandos.get("PYTHON") + ", C++: " + comandos.get("C++");
                        break;
                    case "C++":
                        comandos.put("C++", comandos.get("C++") + 1);
                        respuesta = "Voto: C++" + " Totales: -> Java: " + comandos.get("JAVA")+", Python: " + comandos.get("PYTHON") + ", C++: " + comandos.get("C++");
                        break;
                    default:
                        respuesta = "VOTO NULO";
                }

                byte[] respuestaBytes = new byte[1024];

                DatagramPacket respuestaPacket = new DatagramPacket(
                        respuesta.getBytes(),
                        respuesta.length(),
                        peticion.getAddress(),
                        peticion.getPort()
                );

                socket.send(respuestaPacket);

                System.out.println(respuesta);
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());



        }


    }
}

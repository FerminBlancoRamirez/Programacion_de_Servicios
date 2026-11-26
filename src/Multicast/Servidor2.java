package Multicast;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Servidor2 {
    public static void main(String args[]) throws Exception {
        // FLUJO PARA ENTRADA ESTANDAR
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        // Se crea el socket multicast.
        MulticastSocket ms = new MulticastSocket();
        int Puerto = 4446; // Puerto multicast
        InetAddress grupo = InetAddress.getByName("230.0.0.1"); // Grupo
        String fechaFormateada = "";
        int contador = 0;

        //
        while (contador != 40) {
            System.out.print("Enviamos fecha " + (contador + 1) + ": ");
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            fechaFormateada = LocalDateTime.now().format(formato);
            System.out.println(fechaFormateada);
            // ENVIANDO AL GRUPO
            DatagramPacket paquete = new DatagramPacket(fechaFormateada.getBytes(), fechaFormateada.length(), grupo,
                    Puerto);
            ms.send(paquete);
            try {
                Thread.sleep(15000); // Espera 2 segundos
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            contador++;
        }
        ms.close(); // cierro socket
        System.out.println("Socket cerrado...");
    }
}

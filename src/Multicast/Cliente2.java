package Multicast;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

public class Cliente2 {
    public static void main(String args[]) throws Exception {
        // Se crea el socket multicast
        int Puerto = 4446; // Puerto multicast
        MulticastSocket ms = new MulticastSocket(Puerto);
        InetAddress grupo = InetAddress.getByName("230.0.0.1"); // Grupo
        // Nos unimos al grupo
        ms.joinGroup(grupo);
        String msg = "";
        byte[] buf = new byte[1000];
        //
        while (!msg.trim().equals("*")) {
            // Recibe el paquete del servidor multicast
            DatagramPacket paquete = new DatagramPacket(buf, buf.length);
            ms.receive(paquete);
            msg = new String(paquete.getData());
            System.out.println("Recibo: " + msg.trim());
        }
        ms.leaveGroup(new InetSocketAddress(grupo, Puerto),
                NetworkInterface.getByInetAddress(InetAddress.getLocalHost())); // abandonamos grupo
        ms.close(); // cierra socket
        System.out.println("Socket cerrado...");
    }

    private static NetworkInterface obtenerInterfazActiva() throws SocketException {
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces.hasMoreElements()) {
            NetworkInterface ni = interfaces.nextElement();

            if (ni.isUp() && !ni.isLoopback() && !ni.isVirtual() && ni.supportsMulticast()) {
                return ni;
            }
        }
        return null;
    }
}

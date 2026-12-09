package TCPOrientadoAObjetos.ejercicio1;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {
    public static void main(String[] arg) throws IOException, ClassNotFoundException {
        int numeroPuerto = 6000;
        ServerSocket servidor = new ServerSocket(numeroPuerto);
        System.out.println("Esperando al cliente.....");
        Socket cliente = servidor.accept();

        ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream());
        outObjeto.flush();
        ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream());

        ArrayList<Producto> carrito = (ArrayList<Producto>) inObjeto.readObject();

        String ticketGenerado = GenerarTicket.generarTicket(carrito);

        outObjeto.writeObject(ticketGenerado);
        outObjeto.flush();
        System.out.println("Ticket enviado al cliente.");

        outObjeto.close();
        inObjeto.close();
        cliente.close();
        servidor.close();
    }
}

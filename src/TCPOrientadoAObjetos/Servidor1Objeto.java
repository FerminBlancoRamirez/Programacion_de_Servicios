package TCPOrientadoAObjetos;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class Servidor1Objeto {
    public static void main(String[] arg) throws IOException,
            ClassNotFoundException {
        int numeroPuerto = 6000; // Puerto
        ServerSocket servidor = new ServerSocket(numeroPuerto);
        System.out.println("Esperando al cliente.....");
        Socket cliente = servidor.accept();

        // Se obtiene un stream para leer objetos
        ObjectInputStream inObjeto = new ObjectInputStream(
                cliente.getInputStream());

        ArrayList<Persona> lista = (ArrayList<Persona>) inObjeto.readObject();
        for (Persona p : lista) {
            System.out.println("Recibido: " + p);
            p.setEdad(p.getEdad() + 10);
            p.setNombre(p.getNombre().toUpperCase());
        }

        // Se prepara un flujo de salida para objetos
        ObjectOutputStream outObjeto = new ObjectOutputStream(
                cliente.getOutputStream());
        outObjeto.writeObject(lista); // enviando objeto
        for (Persona p : lista) {
            System.out.println("Nombre: " + p.getNombre() + " Edad: " + p.getEdad());
        }

        // CERRAR STREAMS Y SOCKETS
        outObjeto.close();
        inObjeto.close();
        cliente.close();
        servidor.close();
    }
}

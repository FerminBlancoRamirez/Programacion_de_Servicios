package TCPOrientadoAObjetos;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Cliente1Objeto {
    // Cambiar los roles de recepcion y envio de persona entre servidor y cliente
    Scanner sc = new Scanner(System.in);

    public static void main(String[] arg) throws IOException,
            ClassNotFoundException {
        String Host = "localhost";
        int Puerto = 6000; // puerto remoto
        System.out.println("PROGRAMA CLIENTE INICIADO....");
        Socket cliente = new Socket(Host, Puerto);

        // Se prepara un flujo de salida para objetos
        ObjectOutputStream outObjeto = new ObjectOutputStream(
                cliente.getOutputStream());
        // Se prepara un objeto y se envía
        // En Cliente1Objeto.java
        ArrayList<Persona> lista = LogicaCliente.envioPersonas();
        if (lista == null) {
            lista = new ArrayList<>(); 
        }
        outObjeto.writeObject(lista); 
        for (Persona p : lista) {
            System.out.println("Nombre de persona: " + p.getNombre() + " y su edad: " + p.getEdad());
        }

        // Flujo de entrada para objetos
        ObjectInputStream perEnt = new ObjectInputStream(
                cliente.getInputStream());
        // Se recibe un objeto
        ArrayList<Persona> listaRecibida = (ArrayList<Persona>) perEnt.readObject();
        for (Persona p : listaRecibida) {
            System.out.println("Nombre: " + p.getNombre() + " Edad: " + p.getEdad());
        }

        // CERRAR STREAMS Y SOCKETS
        perEnt.close();
        cliente.close();
        outObjeto.close();
    }
}

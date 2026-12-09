package EjercicioAlquileresTCPObjetos;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {
    public static void main(String[] arg) throws IOException, ClassNotFoundException {
        int numeroPuerto = 6000;
        try (ServerSocket servidor = new ServerSocket(numeroPuerto)) {
            System.out.println("Esperando al cliente.....");
            try (Socket cliente = servidor.accept();
                    ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream())) {
                Object recibido = inObjeto.readObject();
                if (!(recibido instanceof ArrayList<?>)) {
                    throw new IOException("El cliente no envio una lista de casas.");
                }
                ArrayList<Casa> lista = new ArrayList<>();
                for (Object elemento : (ArrayList<?>) recibido) {
                    if (!(elemento instanceof Casa)) {
                        throw new IOException("La lista recibida contiene un elemento que no es una casa.");
                    }
                    lista.add((Casa) elemento);
                }
                ArrayList<String> respuestas = new ArrayList<>();
                long totalAlquileres = 0;

                for (Casa c : lista) {
                    System.out.println("Recibido: " + c);
                    long precioHabitaciones = (long) c.getNumeroHabitaciones() * 75;
                    long precioBaños = (long) c.getNumeroBaños() * 50;
                    int precioTrastero = c.isTrastero() ? 100 : 0;

                    long valorCasa = precioHabitaciones + precioBaños + precioTrastero;
                    totalAlquileres += valorCasa;

                    String textoTrastero = c.isTrastero() ? "con trastero" : "sin trastero";
                    String mensaje = "El alquiler de la casa con " + c.getNumeroHabitaciones() + " habitaciones, "
                            + c.getNumeroBaños() + " baño y " + textoTrastero + " vale: " + valorCasa + "€";

                    respuestas.add(mensaje);
                }

                respuestas.add("El total de los alquileres de las casas es: " + totalAlquileres + "€");

                try (ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream())) {
                    outObjeto.writeObject(respuestas);
                    outObjeto.flush();
                }
            }
        }
    }
}
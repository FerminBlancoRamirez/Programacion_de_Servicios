package EjercicioAlquileresTCPObjetos;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class Cliente {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        String Host = "localhost";
        int Puerto = 6000;
        System.out.println("PROGRAMA CLIENTE INICIADO....");
        try (Socket cliente = new Socket(Host, Puerto);
                ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream())) {
            ArrayList<Casa> lista = LogicaCliente.pedirCasas();
            outObjeto.writeObject(lista);
            outObjeto.flush();

            try (ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream())) {
                Object recibida = inObjeto.readObject();
                if (!(recibida instanceof ArrayList<?>)) {
                    throw new IOException("El servidor no envio una lista de valoraciones.");
                }
                ArrayList<String> valoracionesRecibidas = new ArrayList<>();
                for (Object mensaje : (ArrayList<?>) recibida) {
                    if (!(mensaje instanceof String)) {
                        throw new IOException("La respuesta del servidor contiene un mensaje no valido.");
                    }
                    valoracionesRecibidas.add((String) mensaje);
                }
                System.out.println("\n--- VALORACIONES RECIBIDAS DEL SERVIDOR ---");
                for (String mensaje : valoracionesRecibidas) {
                    System.out.println(mensaje);
                }
            }
        }
    }
}
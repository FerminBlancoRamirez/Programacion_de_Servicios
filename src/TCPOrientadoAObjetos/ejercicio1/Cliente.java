package TCPOrientadoAObjetos.ejercicio1;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] arg) throws IOException, ClassNotFoundException {
        String Host = "localhost";
        int Puerto = 6000;
        System.out.println("PROGRAMA CLIENTE INICIADO....");
        Socket cliente = new Socket(Host, Puerto);

        ObjectOutputStream perSal = new ObjectOutputStream(cliente.getOutputStream());
        perSal.flush();
        ObjectInputStream perEnt = new ObjectInputStream(cliente.getInputStream());

        ArrayList<Producto> carrito = new ArrayList<>();
        String[] productosDisponibles = Producto.getProductosDisponibles();
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- Productos disponibles ---");
        for (String producto : productosDisponibles) {
            System.out.println("- " + producto);
        }

        while (true) {
            System.out.print("\nIntroduce el nombre de un producto o 'salir' para generar el ticket: ");
            String nombreIntroducido = scanner.nextLine().trim();

            if (nombreIntroducido.equalsIgnoreCase("salir")) {
                break;
            }

            String nombreProducto = null;
            for (String producto : productosDisponibles) {
                if (producto.equalsIgnoreCase(nombreIntroducido)) {
                    nombreProducto = producto;
                    break;
                }
            }

            if (nombreProducto == null) {
                System.out.println("Producto no valido elige uno de la lista");
            } else {
                int unidades;
                while (true) {
                    System.out.print("¿Cuantas unidades de " + nombreProducto + " quieres? ");
                    String unidadesIntroducidas = scanner.nextLine().trim();
                    try {
                        unidades = Integer.parseInt(unidadesIntroducidas);
                        if (unidades > 0) {
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Introduce un numero entero mayor que cero");
                        continue;
                    }
                    System.out.println("Introduce un numero entero mayor que cero");
                }

                carrito.add(new Producto(nombreProducto, Producto.inventarPrecio(), unidades));
                System.out.println(nombreProducto + " x" + unidades + " añadido al carrito.");
            }
        }

        System.out.println("\n--- Carrito seleccionado en el Cliente ---");
        Producto.mostrarInfo(carrito);

        perSal.writeObject(carrito);
        perSal.flush();

        String ticketServidor = (String) perEnt.readObject();
        System.out.println("\n" + ticketServidor);

        perEnt.close();
        perSal.close();
        cliente.close();
    }
}

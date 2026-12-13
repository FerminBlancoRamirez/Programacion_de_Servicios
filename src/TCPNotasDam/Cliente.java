package TCPNotasDam;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Asignatura> listaAsignaturas = new ArrayList<>();

        listaAsignaturas.add(new Asignatura("Programacion", "primero"));
        listaAsignaturas.add(new Asignatura("Ingles", "primero"));
        listaAsignaturas.add(new Asignatura("Bases de Datos", "primero"));
        listaAsignaturas.add(new Asignatura("Marcas", "primero"));
        listaAsignaturas.add(new Asignatura("Entornos de Desarrollo", "primero"));
        listaAsignaturas.add(new Asignatura("Sistemas Informaticos", "primero"));
        listaAsignaturas.add(new Asignatura("IPE1", "primero"));

        listaAsignaturas.add(new Asignatura("Acceso a Datos", "segundo"));
        listaAsignaturas.add(new Asignatura("Ingles", "segundo"));
        listaAsignaturas.add(new Asignatura("Desarrollo de Interfaces", "segundo"));
        listaAsignaturas.add(new Asignatura("Programacion Multimedia y Dispositivos Móviles", "segundo"));
        listaAsignaturas.add(new Asignatura("Programacion de Servicios y Procesos", "segundo"));
        listaAsignaturas.add(new Asignatura("Sistemas de Gestion Empresarial", "segundo"));
        listaAsignaturas.add(new Asignatura("IPE2", "segundo"));

        for (Asignatura asignatura : listaAsignaturas) {
            boolean notaValida = false;
            do {
                System.out.print(
                        "Introduce la nota de " + asignatura.getNombre() + " (" + asignatura.getCurso() + " DAM): ");
                String entradaUsuario = sc.nextLine().replace(',', '.');

                try {
                    double nota = Double.parseDouble(entradaUsuario);
                    if (nota >= 0 && nota <= 10) {
                        asignatura.setNota(nota);
                        notaValida = true;
                    } else {
                        System.out.println("Error: La nota debe estar comprendida entre 0 y 10.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Debes introducir un valor numérico válido.");
                }
            } while (!notaValida);
        }

        String host = "localhost";
        int puerto = 5000;

        try (Socket socket = new Socket(host, puerto);
                ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream())) {

            salida.writeObject(listaAsignaturas);
            salida.flush();

            double mediaPrimero = entrada.readDouble();
            double mediaSegundo = entrada.readDouble();
            double mediaTotal = entrada.readDouble();

            System.out.println(" RESULTADOS RECIBIDOS DEL SERVIDOR");
            System.out.println("--------------------------------------------");
            System.out.println("Media de 1º DAM: " + mediaPrimero);
            System.out.println("Media de 2º DAM: " + mediaSegundo);
            System.out.println("Media total del ciclo: " + mediaTotal);

        } catch (IOException e) {
            System.out.println("Error en la comunicación con el servidor: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
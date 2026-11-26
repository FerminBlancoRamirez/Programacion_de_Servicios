package TCPOrientadoAObjetos;

import java.util.ArrayList;
import java.util.Scanner;

public class LogicaCliente {
    public static Scanner sc = new Scanner(System.in);
    // 1. Inicializar siempre el ArrayList
    public static ArrayList<Persona> listaPersona = new ArrayList<>();

    public static ArrayList<Persona> envioPersonas() {

        boolean salir = false;

        while (!salir) {
            System.out.println("Dime el nombre de tu persona: ");
            String nombre = sc.nextLine();
            System.out.println("Dime su edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            listaPersona.add(new Persona(nombre, edad));

            System.out.println("¿Quieres añadir otra persona? (s/n): ");
            String respuesta = sc.nextLine();
            if (respuesta.equalsIgnoreCase("n")) {
                salir = true;
            }
        }

        return listaPersona;
    }
}
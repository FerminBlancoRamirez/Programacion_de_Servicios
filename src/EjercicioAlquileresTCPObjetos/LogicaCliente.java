package EjercicioAlquileresTCPObjetos;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class LogicaCliente {

    public static ArrayList<Casa> pedirCasas() {
        ArrayList<Casa> listaCasas = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int numeroCasas = random.nextInt(10) + 1;
        
        System.out.println("Se van a registrar " + numeroCasas + " casas.");

        for (int i = 0; i < numeroCasas; i++) {
            System.out.println("--- Casa " + (i + 1) + " ---");
            int numeroHabitaciones = pedirNumeroNoNegativo(sc, "Dime el numero de habitaciones de tu casa: ");
            int numeroBaños = pedirNumeroNoNegativo(sc, "Dime el numero de baños de tu casa: ");
            boolean valorTrastero = pedirSiNo(sc, "Tu casa tiene trastero: (si/no)");
            boolean valorGaraje = pedirSiNo(sc, "Tu casa tiene garaje: (si/no)");

            listaCasas.add(new Casa(numeroHabitaciones, numeroBaños, valorTrastero, valorGaraje));
        }
        return listaCasas;
    }

    private static int pedirNumeroNoNegativo(Scanner sc, String pregunta) {
        while (true) {
            System.out.println(pregunta);
            try {
                int numero = Integer.parseInt(sc.nextLine().trim());
                if (numero >= 0) {
                    return numero;
                }
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero entero no negativo.");
                continue;
            }
            System.out.println("El numero no puede ser negativo.");
        }
    }

    private static boolean pedirSiNo(Scanner sc, String pregunta) {
        while (true) {
            System.out.println(pregunta);
            String respuesta = sc.nextLine().trim();
            if (respuesta.equalsIgnoreCase("si") || respuesta.equalsIgnoreCase("sí")) {
                return true;
            }
            if (respuesta.equalsIgnoreCase("no")) {
                return false;
            }
            System.out.println("Responde si o no.");
        }
    }
}
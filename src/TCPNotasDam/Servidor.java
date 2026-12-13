package TCPNotasDam;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {
    public static void main(String[] args) {
        try {
            double sumaPrimero = 0;
            double sumaSegundo = 0;
            int contPrimero = 0;
            int contSegundo = 0;

            ServerSocket servidor = new ServerSocket(5000);

            Socket cliente = servidor.accept();

            ObjectInputStream entrada = new ObjectInputStream(cliente.getInputStream());

            ObjectOutputStream salida = new ObjectOutputStream(cliente.getOutputStream());

            ArrayList<Asignatura> lista = (ArrayList<Asignatura>) entrada.readObject();

            for (Asignatura asignatura : lista) {
                if (asignatura.getCurso().equals("primero")) {
                    sumaPrimero += asignatura.getNota();
                    contPrimero++;
                } else if (asignatura.getCurso().equals("segundo")) {
                    sumaSegundo += asignatura.getNota();
                    contSegundo++;
                }
            }
            double mediaPrimero = (contPrimero > 0) ? (sumaPrimero / contPrimero) : 0.0;
            double mediaSegundo = (contSegundo > 0) ? (sumaSegundo / contSegundo) : 0.0;
            double mediaTotal = ((contPrimero + contSegundo) > 0)
                    ? ((sumaPrimero + sumaSegundo) / (contPrimero + contSegundo))
                    : 0.0;
            salida.writeDouble(mediaPrimero);
            salida.writeDouble(mediaSegundo);
            salida.writeDouble(mediaTotal);
            salida.flush();

            entrada.close();
            salida.close();
            cliente.close();
            servidor.close();
        } catch (IOException e) {
            System.out.println(e.getClass());
        } catch (Exception e1) {
            System.out.println(e1.getClass());
        }
    }
}

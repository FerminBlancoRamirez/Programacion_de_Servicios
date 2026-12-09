package EjercicioAlquileresTCPObjetos;

import java.io.Serializable;

public class Casa implements Serializable {
    private int numeroHabitaciones = 0;
    private int numeroBaños = 0;
    private boolean trastero;
    private boolean garaje;

    public Casa(int numeroHabitaciones, int numeroBaños, boolean trastero, boolean garaje) {
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBaños = numeroBaños;
        this.trastero = trastero;
        this.garaje = garaje;
    }

    public int getNumeroHabitaciones() {
        return numeroHabitaciones;
    }

    public void setNumeroHabitaciones(int numeroHabitaciones) {
        this.numeroHabitaciones = numeroHabitaciones;
    }

    public int getNumeroBaños() {
        return numeroBaños;
    }

    public void setNumeroBaños(int numeroBaños) {
        this.numeroBaños = numeroBaños;
    }

    public boolean isTrastero() {
        return trastero;
    }

    public void setTrastero(boolean trastero) {
        this.trastero = trastero;
    }

    public boolean isGaraje() {
        return garaje;
    }

    public void setGaraje(boolean garaje) {
        this.garaje = garaje;
    }

    @Override
    public String toString() {
        return "Casa [numeroHabitaciones=" + numeroHabitaciones + ", numeroBaños=" + numeroBaños + ", trastero="
                + trastero + ", garaje=" + garaje + "]";
    }
}
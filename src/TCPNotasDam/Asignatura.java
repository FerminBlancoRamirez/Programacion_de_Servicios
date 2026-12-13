package TCPNotasDam;

import java.io.Serializable;

public class Asignatura implements Serializable {
    private String nombre;
    private String curso;
    private double nota;

    public Asignatura(String nombre, String curso) {
        this.nombre = nombre;
        this.curso = curso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
        }
    }

    @Override
    public String toString() {
        return "Asignatura [nombre=" + nombre + ", curso=" + curso + ", nota=" + nota + "]";
    }

    
}

package controlescolar;


public class NodoAlumno {

    private final Alumno alumno;
    private NodoAlumno izquierdo;
    private NodoAlumno derecho;

    public NodoAlumno(Alumno alumno) {
        this.alumno = alumno;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public NodoAlumno getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoAlumno izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoAlumno getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoAlumno derecho) {
        this.derecho = derecho;
    }
}

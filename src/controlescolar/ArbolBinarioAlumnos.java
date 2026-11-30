package controlescolar;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ArbolBinarioAlumnos {

    private NodoAlumno raiz;
    private int totalAlumnos;

    public ArbolBinarioAlumnos() {
        this.raiz = null;
        this.totalAlumnos = 0;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public int getTotalAlumnos() {
        return totalAlumnos;
    }

    public boolean insertar(Alumno alumno) {
        if (alumno == null) {
            return false;
        }
        boolean[] insertado = new boolean[1];
        raiz = insertarRecursivo(raiz, alumno, insertado);
        if (insertado[0]) {
            totalAlumnos++;
        }
        return insertado[0];
    }

    private NodoAlumno insertarRecursivo(NodoAlumno actual, Alumno alumno, boolean[] insertado) {
        if (actual == null) {
            insertado[0] = true;
            return new NodoAlumno(alumno);
        }

        int comparacion = alumno.compareTo(actual.getAlumno());
        if (comparacion < 0) {
            actual.setIzquierdo(insertarRecursivo(actual.getIzquierdo(), alumno, insertado));
        } else if (comparacion > 0) {
            actual.setDerecho(insertarRecursivo(actual.getDerecho(), alumno, insertado));
        }
        // Si comparacion == 0, la matrícula ya existe y no se duplica.
        return actual;
    }

    public Alumno buscarPorMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            return null;
        }

        NodoAlumno actual = raiz;
        while (actual != null) {
            int comparacion = Alumno.compararMatriculas(matricula, actual.getAlumno().getMatricula());
            if (comparacion == 0) {
                return actual.getAlumno();
            }
            actual = comparacion < 0 ? actual.getIzquierdo() : actual.getDerecho();
        }
        return null;
    }

    public List<Alumno> obtenerTodosEnOrden() {
        List<Alumno> resultado = new ArrayList<>();
        recorrerInorden(raiz, alumno -> true, resultado);
        return resultado;
    }

    public List<Alumno> obtenerConProrrogasPendientes() {
        List<Alumno> resultado = new ArrayList<>();
        recorrerInorden(raiz, Alumno::tieneProrrogasPendientes, resultado);
        return resultado;
    }

    private void recorrerInorden(NodoAlumno nodo, Predicate<Alumno> filtro, List<Alumno> destino) {
        if (nodo == null) {
            return;
        }
        recorrerInorden(nodo.getIzquierdo(), filtro, destino);
        if (filtro.test(nodo.getAlumno())) {
            destino.add(nodo.getAlumno());
        }
        recorrerInorden(nodo.getDerecho(), filtro, destino);
    }

    public String generarRepresentacionArbol() {
        if (raiz == null) {
            return "(Árbol vacío)";
        }
        StringBuilder sb = new StringBuilder();
        construirRepresentacion(raiz, "", true, true, sb);
        return sb.toString();
    }

    private void construirRepresentacion(
            NodoAlumno nodo,
            String prefijo,
            boolean esDerecho,
            boolean esRaiz,
            StringBuilder sb
    ) {
        if (nodo == null) {
            return;
        }

        if (nodo.getDerecho() != null) {
            String nuevoPrefijo = esRaiz ? "" : prefijo + (esDerecho ? "    " : "│   ");
            construirRepresentacion(nodo.getDerecho(), nuevoPrefijo, true, false, sb);
        }

        Alumno a = nodo.getAlumno();
        if (esRaiz) {
            sb.append("RAÍZ ");
        } else {
            sb.append(prefijo).append(esDerecho ? "┌── " : "└── ");
        }
        sb.append(String.format("[%s] %s (Prórrogas: %d)%n",
                a.getMatricula(), a.getNombre(), a.getProrrogasPendientes()));

        if (nodo.getIzquierdo() != null) {
            String nuevoPrefijo = esRaiz ? "" : prefijo + (esDerecho ? "│   " : "    ");
            construirRepresentacion(nodo.getIzquierdo(), nuevoPrefijo, false, false, sb);
        }
    }
}

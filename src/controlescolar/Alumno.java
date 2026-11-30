package controlescolar;

import java.math.BigInteger;


public class Alumno implements Comparable<Alumno> {

    private final String matricula;
    private final String nombre;
    private final int cuatrimestre;
    private final int prorrogasPendientes;

    public Alumno(String matricula, String nombre, int cuatrimestre, int prorrogasPendientes) {
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("La matrícula no puede estar vacía.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del alumno no puede estar vacío.");
        }
        if (cuatrimestre < 1) {
            throw new IllegalArgumentException("El cuatrimestre debe ser mayor o igual a 1.");
        }
        if (prorrogasPendientes < 0) {
            throw new IllegalArgumentException("La cantidad de prórrogas pendientes no puede ser negativa.");
        }

        this.matricula = matricula.trim();
        this.nombre = nombre.trim();
        this.cuatrimestre = cuatrimestre;
        this.prorrogasPendientes = prorrogasPendientes;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public int getProrrogasPendientes() {
        return prorrogasPendientes;
    }

    public boolean tieneProrrogasPendientes() {
        return prorrogasPendientes > 0;
    }

    public static int compararMatriculas(String m1, String m2) {
        String a = m1 == null ? "" : m1.trim();
        String b = m2 == null ? "" : m2.trim();

        boolean aNumerica = a.matches("^\\d+$");
        boolean bNumerica = b.matches("^\\d+$");

        if (aNumerica && bNumerica) {
            int cmp = new BigInteger(a).compareTo(new BigInteger(b));
            return cmp != 0 ? cmp : a.compareTo(b);
        }
        if (aNumerica) {
            return -1;
        }
        if (bNumerica) {
            return 1;
        }

        int cmp = a.compareToIgnoreCase(b);
        return cmp != 0 ? cmp : a.compareTo(b);
    }

    @Override
    public int compareTo(Alumno otro) {
        return compararMatriculas(this.matricula, otro.matricula);
    }

    @Override
    public String toString() {
        return String.format(
                "Matrícula: %s | Nombre: %s | Cuatrimestre: %d | Prórrogas pendientes: %d",
                matricula, nombre, cuatrimestre, prorrogasPendientes
        );
    }
}

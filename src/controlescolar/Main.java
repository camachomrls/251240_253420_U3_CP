package controlescolar;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArbolBinarioAlumnos arbol = new ArbolBinarioAlumnos();
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.println("============================================================");
        System.out.println("   CONTROL ESCOLAR - CASO PRÁCTICO #6 (ÁRBOL BINARIO ABB)   ");
        System.out.println("============================================================");

        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            String opcion = leerLinea(scanner, "Seleccione una opción: ");
            if (opcion == null) {
                break;
            }

            switch (opcion.trim()) {
                case "1" -> agregarEstudiante(arbol, scanner);
                case "2" -> visualizarListaCompleta(arbol);
                case "3" -> visualizarAlumnosConProrrogas(arbol);
                case "4" -> buscarEstudiante(arbol, scanner);
                case "5" -> visualizarEstructuraArbol(arbol);
                case "6" -> cargarDatosEjemplo(arbol);
                case "0" -> {
                    System.out.println("\nSaliendo...");
                    continuar = false;
                }
                default -> System.out.println("\nOpción no válida. Elija un número del 0 al 6.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("MENÚ PRINCIPAL");
        System.out.println("  1. Agregar estudiante");
        System.out.println("  2. Visualizar lista completa de alumnos (matrícula y nombre)");
        System.out.println("  3. Visualizar alumnos con prórrogas de pago pendientes");
        System.out.println("  4. Buscar estudiante por matrícula");
        System.out.println("  5. Visualizar estructura del árbol binario");
        System.out.println("  6. Cargar datos de ejemplo");
        System.out.println("  0. Salir");
        System.out.println("------------------------------------------------------------");
    }

    private static void agregarEstudiante(ArbolBinarioAlumnos arbol, Scanner scanner) {
        System.out.println("\n--- Agregar nuevo estudiante ---");

        int matricula;
        while (true) {
            System.out.print("Matrícula (entero mayor a 0): ");
            try {
                matricula = Integer.parseInt(scanner.nextLine().trim());
                if (matricula > 0) {
                    break;
                }
                System.out.println("Error: Ingresa un número entero válido mayor a 0.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número entero válido mayor a 0.");
            }
        }

        String nombre;
        while (true) {
            System.out.print("Nombre completo: ");
            nombre = scanner.nextLine();
            if (!nombre.trim().isEmpty()) {
                nombre = nombre.trim();
                break;
            }
            System.out.println("Error: El nombre no puede quedar vacío.");
        }

        int cuatrimestre;
        while (true) {
            System.out.print("Cuatrimestre (entero mayor o igual a 1): ");
            try {
                cuatrimestre = Integer.parseInt(scanner.nextLine().trim());
                if (cuatrimestre >= 1) {
                    break;
                }
                System.out.println("Error: Ingresa un número entero válido mayor o igual a 1.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número entero válido mayor o igual a 1.");
            }
        }

        int prorrogas;
        while (true) {
            System.out.print("Cantidad de prórrogas pendientes (entero mayor o igual a 0): ");
            try {
                prorrogas = Integer.parseInt(scanner.nextLine().trim());
                if (prorrogas >= 0) {
                    break;
                }
                System.out.println("Error: Ingresa un número entero válido mayor o igual a 0.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número entero válido mayor o igual a 0.");
            }
        }

        try {
            Alumno nuevo = new Alumno(String.valueOf(matricula), nombre, cuatrimestre, prorrogas);
            if (arbol.insertar(nuevo)) {
                System.out.println("[Éxito] Estudiante registrado correctamente en el árbol: " + nuevo);
            } else {
                System.out.println("[Aviso] Ya existe un estudiante registrado con la matrícula '"
                        + nuevo.getMatricula() + "'. No se admiten duplicados.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("[Error] " + ex.getMessage());
        }
    }

    private static void visualizarListaCompleta(ArbolBinarioAlumnos arbol) {
        System.out.println("\n--- Lista completa de alumnos (ordenada por matrícula) ---");
        List<Alumno> alumnos = arbol.obtenerTodosEnOrden();
        if (alumnos.isEmpty()) {
            System.out.println("No hay estudiantes registrados actualmente.");
            return;
        }

        System.out.printf("%-14s | %-35s%n", "Matrícula", "Nombre");
        System.out.println("---------------+------------------------------------");
        for (Alumno alumno : alumnos) {
            System.out.printf("%-14s | %-35s%n", alumno.getMatricula(), alumno.getNombre());
        }
        System.out.println("Total de alumnos registrados: " + alumnos.size());
    }

    private static void visualizarAlumnosConProrrogas(ArbolBinarioAlumnos arbol) {
        System.out.println("\n--- Alumnos con prórrogas de pago pendientes (ordenados por matrícula) ---");
        List<Alumno> alumnosConProrrogas = arbol.obtenerConProrrogasPendientes();
        if (alumnosConProrrogas.isEmpty()) {
            System.out.println("No hay estudiantes con prórrogas de pago pendientes de liquidar.");
            return;
        }

        System.out.printf("%-14s | %-35s | %-20s%n", "Matrícula", "Nombre", "Prórrogas pendientes");
        System.out.println("---------------+------------------------------------+---------------------");
        int totalProrrogas = 0;
        for (Alumno alumno : alumnosConProrrogas) {
            System.out.printf("%-14s | %-35s | %-20d%n",
                    alumno.getMatricula(), alumno.getNombre(), alumno.getProrrogasPendientes());
            totalProrrogas += alumno.getProrrogasPendientes();
        }
        System.out.printf("Alumnos con adeudo de prórroga: %d | Total de prórrogas pendientes: %d%n",
                alumnosConProrrogas.size(), totalProrrogas);
    }

    private static void buscarEstudiante(ArbolBinarioAlumnos arbol, Scanner scanner) {
        System.out.println("\n--- Buscar estudiante por matrícula ---");
        String matricula = leerTextoNoVacio(scanner, "Ingrese la matrícula a buscar: ");
        if (matricula == null) {
            return;
        }

        Alumno encontrado = arbol.buscarPorMatricula(matricula);
        if (encontrado == null) {
            System.out.println("[Aviso] No se encontró ningún estudiante con la matrícula '" + matricula + "'.");
        } else {
            System.out.println("[Encontrado] " + encontrado);
        }
    }

    private static void visualizarEstructuraArbol(ArbolBinarioAlumnos arbol) {
        System.out.println("\n--- Estructura del Árbol Binario de Búsqueda ---");
        System.out.print(arbol.generarRepresentacionArbol());
        if (arbol.estaVacio()) {
            System.out.println();
        }
    }

    private static void cargarDatosEjemplo(ArbolBinarioAlumnos arbol) {
        Alumno[] ejemplos = {
                new Alumno("2024050", "Carlos Ramírez López", 4, 2),
                new Alumno("2024015", "Ana Sofía Torres", 2, 0),
                new Alumno("2024082", "Luis Fernando Gómez", 7, 3),
                new Alumno("2024008", "Valeria Morales Cruz", 1, 1),
                new Alumno("2024033", "Jorge Iván Herrera", 5, 0),
                new Alumno("2024067", "Mariana Castillo Vega", 6, 1)
        };

        int insertados = 0;
        for (Alumno alumno : ejemplos) {
            if (arbol.insertar(alumno)) {
                insertados++;
            }
        }
        System.out.printf("%n[Éxito] Se insertaron %d de %d estudiantes de ejemplo (total en árbol: %d).%n",
                insertados, ejemplos.length, arbol.getTotalAlumnos());
    }

    private static String leerLinea(Scanner scanner, String etiqueta) {
        System.out.print(etiqueta);
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }

    private static String leerTextoNoVacio(Scanner scanner, String etiqueta) {
        while (true) {
            String entrada = leerLinea(scanner, etiqueta);
            if (entrada == null) {
                return null;
            }
            String limpio = entrada.trim();
            if (!limpio.isEmpty()) {
                return limpio;
            }
            System.out.println("[Aviso] Este campo es obligatorio. Intente nuevamente.");
        }
    }

    private static Integer leerEnteroMinimo(Scanner scanner, String etiqueta, int minimo) {
        while (true) {
            String entrada = leerLinea(scanner, etiqueta);
            if (entrada == null) {
                return null;
            }
            try {
                int valor = Integer.parseInt(entrada.trim());
                if (valor >= minimo) {
                    return valor;
                }
                System.out.printf("[Aviso] El valor debe ser mayor o igual a %d.%n", minimo);
            } catch (NumberFormatException ex) {
                System.out.println("[Aviso] Ingrese un número entero válido.");
            }
        }
    }
}

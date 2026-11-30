# Control Escolar — Caso Práctico #6 (Árbol Binario en Java)

Programa de consola en Java que implementa un **Árbol Binario de Búsqueda (ABB) artesanal** para gestionar el registro y consulta de alumnos en el área de Control Escolar durante el periodo de inscripciones.

## Estructura del proyecto

- `src/controlescolar/Alumno.java`: Modelo de estudiante con `matricula`, `nombre`, `cuatrimestre` y `prorrogasPendientes`, además de la lógica de comparación por matrícula (`Comparable<Alumno>`).
- `src/controlescolar/NodoAlumno.java`: Nodo binario artesanal con referencias `izquierdo` y `derecho`.
- `src/controlescolar/ArbolBinarioAlumnos.java`: Implementación del Árbol Binario de Búsqueda con inserción ordenada sin duplicados, búsqueda por matrícula, recorrido inorden completo, recorrido inorden filtrado por prórrogas pendientes y visualización ASCII del árbol.
- `src/controlescolar/Main.java`: Menú interactivo de consola para simular las operaciones de Control Escolar.

## Funcionalidades

1. **Agregar estudiante** manteniendo el árbol ordenado por matrícula (sin duplicados).
2. **Visualizar lista completa de alumnos** (`matrícula` y `nombre`), ordenada ascendentemente mediante recorrido inorden.
3. **Visualizar alumnos con prórrogas de pago pendientes** (`matrícula`, `nombre` y `cantidad de prórrogas`), filtrando únicamente quienes tienen `prorrogasPendientes > 0`.
4. **Buscar estudiante por matrícula** mostrando todos sus datos.
5. **Visualizar estructura del árbol binario** en formato ASCII.
6. **Cargar datos de ejemplo** para pruebas rápidas.

## Compilación y ejecución

Desde la carpeta raíz `ControlEscolarArbolBinario`:

```powershell
javac -encoding UTF-8 -d bin src\controlescolar\*.java
java -Dfile.encoding=UTF-8 -cp bin controlescolar.Main
```

*(Si `javac`/`java` no están en el `PATH`, anteponer la ruta al directorio `bin` del JDK instalado, por ejemplo `"C:\Users\danie\.jdks\temurin-21\bin\javac.exe"`).*

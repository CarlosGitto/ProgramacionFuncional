
package org.example;

import org.example.entidades.Alumno;
import org.example.entidades.Empleado;
import org.example.entidades.Libro;
import org.example.entidades.Producto;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // System.out.println("--- RESOLVIENDO CASO 1 ---");
        // resolverCaso1();

        // System.out.println("\n--- RESOLVIENDO CASO 2 ---");
        // resolverCaso2();

        // System.out.println("\n--- RESOLVIENDO CASO 3 ---");
        // resolverCaso3();

        System.out.println("\n--- RESOLVIENDO CASO 4 ---");
        resolverCaso4();
    }

    // CASO PRACTICO 1 - LISTA DE ALUMNOS
    private static void resolverCaso1() {

        List<Alumno> alumnos = List.of(
                new Alumno("Ana", 9.5, "1A"),
                new Alumno("Luis", 6.0, "1B"),
                new Alumno("Marta", 8.0, "1A"),
                new Alumno("Juan", 4.5, "1C"),
                new Alumno("Pedro", 7.0, "1B"),
                new Alumno("Lucia", 10.0, "1A"),
                new Alumno("Carlos", 5.8, "1C"),
                new Alumno("Sofia", 8.2, "1B"));

        // 1. Obtener los nombres de los alumnos aprobados (nota ≥ 7)
        // en mayúsculas y ordenados.

        List<String> aprobados = alumnos.stream() // Inicia el stream
                .filter(alumno -> alumno.getNota() >= 7.0) // Filtra usando el getter
                .map(alumno -> alumno.getNombre().toUpperCase()) // Mapea usando el getter y pasa a mayúsculas
                .sorted() // Ordena alfabéticamente
                .collect(Collectors.toList()); // Recolecta en una nueva Lista

        System.out.println("Alumnos aprobados (ordenados y en mayúsculas):");
        aprobados.forEach(System.out::println);

        // 2. Calcular el promedio general de notas.
        double promedioGeneral = alumnos.stream()
                .mapToDouble(alumno -> alumno.getNota()) // Extrae solo la nota (double)
                .average() // Calcula el promedio
                .orElse(0.0); // Si el stream estuviera vacío, devuelve 0.0

        System.out.println("\nPromedio general de notas: " + promedioGeneral);

        // 3. Agrupar alumnos por curso usando Collectors.groupingBy().
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(alumno -> alumno.getCurso()));

        // Imprimimos el resultado (un Map)
        System.out.println("\nAlumnos agrupados por curso:");

        // Iteramos sobre el mapa para mostrarlo
        alumnosPorCurso.forEach((curso, listaDeAlumnos) -> {
            System.out.println("Curso: " + curso);
            // Usamos un forEach anidado para imprimir los nombres
            listaDeAlumnos.forEach(alumno -> {
                System.out.println("  - " + alumno.getNombre() + " (Nota: " + alumno.getNota() + ")");
            });
        });

        // 4. Obtener los 3 mejores promedios (alumnos).

        List<Alumno> top3Alumnos = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("\nLos 3 alumnos con mejores notas:");
        top3Alumnos.forEach(alumno -> {
            System.out.println("  - " + alumno.getNombre() + " (Nota: " + alumno.getNota() + ")");
        });
    }

    // CASO PRACTICO 2
    private static void resolverCaso2() {

        List<Producto> productos = List.of(
                new Producto("Laptop", "Tecnología", 1200.50, 10),
                new Producto("Mouse", "Tecnología", 45.99, 50),
                new Producto("Café", "Alimentos", 8.75, 100),
                new Producto("Silla", "Hogar", 150.00, 20),
                new Producto("Teclado", "Tecnología", 80.00, 30),
                new Producto("Leche", "Alimentos", 1.99, 80));

        // 1. Listar productos con precio > 100, ordenados por precio descendente.
        List<Producto> productosCaros = productos.stream()
                .filter(producto -> producto.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());

        System.out.println("Productos con precio mayor a 100 (ordenados):");
        productosCaros.forEach(p -> {
            System.out.println("  - " + p.getNombre() + " (Precio: $" + p.getPrecio() + ")");
        });

        // 2. Agrupar productos por categoría y calcular el stock total.
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        producto -> producto.getCategoria(),
                        Collectors.summingInt(producto -> producto.getStock())));

        System.out.println("\nStock total por categoría:");
        stockPorCategoria.forEach((categoria, stockTotal) -> {
            System.out.println("  - " + categoria + ": " + stockTotal + " unidades");
        });

        // 3. Generar un String separando con ";" cada producto (nombre y precio) [cite:
        // 31, 32]

        String reporteProductos = productos.stream()
                .map(p -> p.getNombre() + " ($" + p.getPrecio() + ")")
                .collect(Collectors.joining("; ")); // El separador que pide el PDF

        System.out.println("\nReporte de productos (unido por ';'):");
        System.out.println(reporteProductos);

        // 4. Calcular el precio promedio general y por categoría. [cite: 33]

        // 4a. Promedio General (similar al Caso 1)
        double promedioPrecioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);

        System.out.println("\nPrecio promedio general: $" + String.format("%.2f", promedioPrecioGeneral));

        // 4b. Promedio por Categoría

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)));

        System.out.println("\nPrecio promedio por categoría:");
        promedioPorCategoria.forEach((categoria, promedio) -> {
            System.out.println("  - " + categoria + ": $" + String.format("%.2f", promedio));
        });
    }

    // CASO PRACTICO 3
    private static void resolverCaso3() {

        List<Libro> libros = List.of(
                new Libro("El Aleph", "Borges", 150, 25.50),
                new Libro("Cien Años de Soledad", "García Márquez", 450, 45.99),
                new Libro("Rayuela", "Cortázar", 580, 50.00),
                new Libro("Ficciones", "Borges", 200, 30.00),
                new Libro("La Casa de los Espíritus", "Allende", 500, 48.75));

        // 1. Listar títulos de libros con > 300 páginas, ordenados alfabéticamente.
        // [cite: 48]
        List<String> titulosLargos = libros.stream()
                .filter(libro -> libro.getPaginas() > 300) // Filtra por páginas
                .map(Libro::getTitulo) // Obtiene solo el título
                .sorted() // Ordena alfabéticamente
                .collect(Collectors.toList());

        System.out.println("Títulos de libros con más de 300 páginas:");
        titulosLargos.forEach(titulo -> System.out.println("  - " + titulo));

        // 2. Calcular el promedio de páginas de todos los libros.
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0.0);

        System.out.println("\nPromedio de páginas: " + String.format("%.2f", promedioPaginas));

        // 3. Agrupar libros por autor y contar cuántos libros tiene cada uno.
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()));

        System.out.println("\nCantidad de libros por autor:");
        librosPorAutor.forEach((autor, cantidad) -> {
            System.out.println("  - " + autor + ": " + cantidad + " libro(s)");
        });

        // 4. Obtener el libro más caro de la lista. [cite: 51]

        System.out.println("\nLibro más caro:");
        libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio)) // Compara por precio
                .ifPresent(libroCaro -> { // Maneja el Optional de forma segura
                    System.out.println("  - " + libroCaro.getTitulo() + " ($" + libroCaro.getPrecio() + ")");
                });
    }

    // CASO PRACTICO 4
    private static void resolverCaso4() {

        List<Empleado> empleados = List.of(
                new Empleado("Juan", "Ventas", 2500, 30),
                new Empleado("Ana", "Marketing", 1800, 25),
                new Empleado("Pedro", "Ventas", 3000, 35),
                new Empleado("Maria", "IT", 4000, 28),
                new Empleado("Luis", "Marketing", 1900, 40));

        // 1. Empleados con salario > 2000, ordenados por salario descendente.
        List<Empleado> empleadosMejorPagados = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .collect(Collectors.toList());

        System.out.println("Empleados con salario mayor a 2000:");
        empleadosMejorPagados.forEach(e -> {
            System.out.println("  - " + e.getNombre() + " (Salario: $" + e.getSalario() + ")");
        });

        // 2. Calcular el salario promedio general.
        double salarioPromedio = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);

        System.out.println("\nSalario promedio general: $" + String.format("%.2f", salarioPromedio));

        // 3. Agrupar por departamento y sumar salarios (Downstream Collector).

        Map<String, Double> salariosPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)));

        System.out.println("\nSuma de salarios por departamento:");
        salariosPorDepto.forEach((depto, suma) -> {
            System.out.println("  - " + depto + ": $" + String.format("%.2f", suma));
        });

        // 4. Obtener los nombres de los 2 empleados más jóvenes.
        List<String> empleadosMasJovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad)) // Ordena por edad (ascendente)
                .limit(2) // Toma los primeros 2
                .map(Empleado::getNombre) // Transforma a String (solo el nombre)
                .collect(Collectors.toList());

        System.out.println("\nLos 2 empleados más jóvenes:");
        empleadosMasJovenes.forEach(nombre -> System.out.println("  - " + nombre));
    }

}

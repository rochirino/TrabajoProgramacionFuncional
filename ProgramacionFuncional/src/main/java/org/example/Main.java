package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.List;
import java.util.Map;
import java.util.Arrays;
import java.util.*;
import java.util.stream.*;
public class Main {
    public static void main(String[] args) {

    //Ejercicio numero 1

        List<Alumno> alumnos = List.of(
                new Alumno("Juan", 8, "Matemáticas"),
                new Alumno("Ana", 9, "Matemáticas"),
                new Alumno("Luis", 6, "Historia"),
                new Alumno("Carla", 7, "Historia"),
                new Alumno("Pedro", 5, "Geografía"),
                new Alumno("Lucía", 10, "Geografía")
        );

        AlumnoService service = new AlumnoService();

        System.out.println("Aprobados:");
        System.out.println(service.obtenerAprobados(alumnos));

        System.out.println(" Promedio general:");
        System.out.println(service.calcularPromedio(alumnos));

        System.out.println("Agrupados por curso:");
        Map<String, List<Alumno>> agrupado = service.agruparPorCurso(alumnos);
        agrupado.forEach((curso, lista) -> System.out.println(curso + ": " + lista));

        System.out.println(" Top 3 mejores:");
        System.out.println(service.top3(alumnos));

//ejercicio numero 2
        ProductoService service1 = new ProductoService();

        List<Producto> productos = List.of(
                new Producto("Teclado", "Periféricos", 150.0, 10),
                new Producto("Mouse", "Periféricos", 80.0, 20),
                new Producto("Monitor", "Pantallas", 300.0, 5),
                new Producto("Cable HDMI", "Accesorios", 50.0, 15)
        );

        System.out.println(" Productos > 100 ordenados desc:");
        service1.productosCaros(productos).forEach(System.out::println);

        System.out.println("Stock total por categoría:");
        Map<String, Integer> stockMap = service1.stockPorCategoria(productos);
        stockMap.forEach((cat, stk) -> System.out.println(cat + " = " + stk));

        System.out.println(" Cadena de productos:");
        System.out.println(service1.stringProductos(productos));

        System.out.println("Promedio general:");
        System.out.println(service1.promedioGeneral(productos));

        System.out.println(" Promedio por categoría:");
        service1.promedioPorCategoria(productos)
                .forEach((cat, prom) -> System.out.println(cat + " = " + prom));

    //Ejercicio numero 3
        LibroService service3 = new LibroService();

        List<Libro> libros = List.of(
                new Libro("El Quijote", "Cervantes", 863, 1200.0),
                new Libro("1984", "George Orwell", 328, 900.0),
                new Libro("El Principito", "Antoine de Saint-Exupéry", 120, 500.0),
                new Libro("Cien años de soledad", "Gabriel García Márquez", 417, 1100.0),
                new Libro("Fahrenheit 451", "Ray Bradbury", 249, 700.0)
        );

        System.out.println(" Libros con más de 300 páginas:");
        service3.librosLargosOrdenados(libros).forEach(System.out::println);

        System.out.println("Promedio de páginas:");
        System.out.println(service3.promedioPaginas(libros));

        System.out.println(" Libros por autor:");
        service3.cantidadPorAutor(libros)
                .forEach((autor, cantidad) ->
                        System.out.println(autor + ": " + cantidad));

        System.out.println(" Libro más caro:");
        service3.libroMasCaro(libros)
                .ifPresent(System.out::println);
    //Ejercicio numero 4

        EmpleadoService service4 = new EmpleadoService();

        List<Empleado> empleados = List.of(
                new Empleado("Juan Pérez", "Ventas", 2500, 30),
                new Empleado("Ana Gómez", "IT", 3200, 26),
                new Empleado("Carlos López", "Recursos Humanos", 1800, 35),
                new Empleado("María Díaz", "IT", 2900, 23),
                new Empleado("Pedro Fernández", "Ventas", 2100, 28)
        );

        System.out.println("Empleados con salario > 2000 (descendente):");
        service4.empleadosSalarioAlto(empleados).forEach(System.out::println);

        System.out.println("alario promedio general:");
        System.out.println(service4.salarioPromedio(empleados));

        System.out.println("Suma de salarios por departamento:");
        service4.salarioPorDepartamento(empleados)
                .forEach((dep, suma) -> System.out.println(dep + ": $" + suma));

        System.out.println("Dos empleados más jóvenes:");
        service4.empleadosMasJovenes(empleados).forEach(System.out::println);


    }
}
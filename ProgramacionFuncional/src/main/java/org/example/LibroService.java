package org.example;
import java.util.*;
import java.util.stream.*;

public class LibroService {

    //  Libros con más de 300 páginas, ordenados alfabéticamente por título
    public List<String> librosLargosOrdenados(List<Libro> libros) {
        return libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .collect(Collectors.toList());
    }

    //  Promedio de páginas de todos los libros
    public double promedioPaginas(List<Libro> libros) {
        return libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0);
    }

    //  Agrupar por autor y contar cuántos libros tiene cada uno
    public Map<String, Long> cantidadPorAutor(List<Libro> libros) {
        return libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
    }

    //  Obtener el libro más caro
    public Optional<Libro> libroMasCaro(List<Libro> libros) {
        return libros.stream()
                .max(Comparator.comparing(Libro::getPrecio));
    }
}
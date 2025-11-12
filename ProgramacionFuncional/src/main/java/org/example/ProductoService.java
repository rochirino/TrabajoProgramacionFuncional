package org.example;

import java.util.*;
import java.util.stream.Collectors;
public class ProductoService {

    public List<Producto> productosCaros(List<Producto> productos) {
        return productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparing(Producto::getPrecio).reversed())
                .collect(Collectors.toList());
    }

    public Map<String, Integer> stockPorCategoria(List<Producto> productos) {
        return productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
    }

    public String stringProductos(List<Producto> productos) {
        return productos.stream()
                .map(p -> p.getNombre() + " ($" + p.getPrecio() + ")")
                .collect(Collectors.joining("; "));
    }

    public double promedioGeneral(List<Producto> productos) {
        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0);
    }

    public Map<String, Double> promedioPorCategoria(List<Producto> productos) {
        return productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
    }
}
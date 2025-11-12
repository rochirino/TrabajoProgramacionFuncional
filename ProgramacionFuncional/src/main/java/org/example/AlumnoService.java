package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class AlumnoService {

    //  Aprobados ordenados
    public List<String> obtenerAprobados(List<Alumno> alumnos) {
        return alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .toList();
    }

    //  Promedio general
    public double calcularPromedio(List<Alumno> alumnos) {
        return alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0);
    }

    //  Agrupar por curso
    public Map<String, List<Alumno>> agruparPorCurso(List<Alumno> alumnos) {
        return alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
    }

    //  Top 3 mejores estudiantes
    public List<Alumno> top3(List<Alumno> alumnos) {
        return alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .toList();
    }
}
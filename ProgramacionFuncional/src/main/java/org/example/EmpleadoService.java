package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmpleadoService {

    //  Empleados con salario > 2000, ordenados descendentemente
    public List<Empleado> empleadosSalarioAlto(List<Empleado> empleados) {
        return empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparing(Empleado::getSalario).reversed())
                .collect(Collectors.toList());
    }

    //  Salario promedio general
    public double salarioPromedio(List<Empleado> empleados) {
        return empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0);
    }

    //  Agrupar por departamento y sumar salarios
    public Map<String, Double> salarioPorDepartamento(List<Empleado> empleados) {
        return empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
    }

    //  Obtener nombres de los 2 empleados más jóvenes
    public List<String> empleadosMasJovenes(List<Empleado> empleados) {
        return empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .collect(Collectors.toList());
    }
}
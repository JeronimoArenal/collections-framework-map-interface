package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class App {

    public static void main(String[] args) {

        /**
         * ¿Cuándo usar cada una?
         * Declaración	            ¿Puedo añadir (add)?	          ¿Puedo leer (get)?	            Uso principal
         * List<Persona>	        SÍ (Cualquier subclase)	          SÍ (Como Persona)	    El 90% de los casos. Cuando manejas la lista tú mismo.
         * List<? extends Persona>	NO (Casi nada)	                  SÍ (Como Persona)	    Para métodos que solo leen datos de forma segura.
         * List<? super Persona>	SÍ (Solo Personas/subclases)	  NO (Solo como Object)	Para métodos que solo escriben datos.
         */

//    List<? extends Persona> listadoGenerico = null;
//    List<? super Persona> listadogenerico = new ArrayList<>();
    List<Persona> listadoGenerico = new ArrayList<>();      //Es la única que permite añadir objetos y usar sus metodos

    Empleado emp1 = Empleado.builder()
            .nombre("Jorge Francisco")
            .primerApellido("Alborch")
            .segundoApellido("Villar")
            .genero(Genero.MASCULINO)
            .fechaNacimiento(LocalDate.of(1973, Month.JUNE, 23))
            .dpto(Dpto.INFORMATICA)
            .salario(new BigDecimal(3500.50))
            .fechaAlta(LocalDate.of(1998, Month.SEPTEMBER,22))
            .build();

        Empleado emp2 = Empleado.builder()
                .nombre("Andrés")
                .primerApellido("Alonso")
                .segundoApellido("Pelaez")
                .genero(Genero.MASCULINO)
                .fechaNacimiento(LocalDate.of(1983, Month.SEPTEMBER, 23))
                .dpto(Dpto.INFORMATICA)
                .salario(new BigDecimal(3400.50))
                .fechaAlta(LocalDate.of(1995, Month.SEPTEMBER,22))
                .build();

        Empleado emp3 = Empleado.builder()
                .nombre("Jerónimo")
                .primerApellido("Arenal")
                .segundoApellido("Gómez")
                .genero(Genero.MASCULINO)
                .fechaNacimiento(LocalDate.of(1968, Month.OCTOBER, 20))
                .dpto(Dpto.CONTABILIDAD)
                .salario(new BigDecimal(3600.50))
                .fechaAlta(LocalDate.of(1977, Month.JANUARY,4))
                .build();
        Empleado emp4 = Empleado.builder()
                .nombre("Carolina")
                .primerApellido("Garzón")
                .segundoApellido("Becerra")
                .genero(Genero.FEMENINO)
                .fechaNacimiento(LocalDate.of(2001, Month.JUNE, 7))
                .dpto(Dpto.INFORMATICA)
                .salario(new BigDecimal(3700.50))
                .fechaAlta(LocalDate.of(2020, Month.SEPTEMBER,10))
                .build();

        Empleado emp5 = Empleado.builder()
                .nombre("Mariana")
                .primerApellido("Garzón")
                .segundoApellido("Villar")
                .genero(Genero.FEMENINO)
                .fechaNacimiento(LocalDate.of(2000, Month.AUGUST, 4))
                .dpto(Dpto.FINANZAS)
                .salario(new BigDecimal(3300.50))
                .fechaAlta(LocalDate.of(2022, Month.SEPTEMBER,25))
                .build();

        Empleado emp6 = Empleado.builder()
                .nombre("Francisca")
                .primerApellido("Alvarez")
                .segundoApellido("Gonzalez")
                .genero(Genero.FEMENINO)
                .fechaNacimiento(LocalDate.of(1995, Month.DECEMBER, 10))
                .dpto(Dpto.RRHH)
                .salario(new BigDecimal(2500.50))
                .fechaAlta(LocalDate.of(2010, Month.SEPTEMBER,5))
                .build();

        Empleado emp7 = Empleado.builder()
                .nombre("Maricarmen")
                .primerApellido("Becerra")
                .segundoApellido("Martinez")
                .genero(Genero.FEMENINO)
                .fechaNacimiento(LocalDate.of(2003, Month.FEBRUARY, 14))
                .dpto(Dpto.FINANZAS)
                .salario(new BigDecimal(2600.50))
                .fechaAlta(LocalDate.of(2021, Month.SEPTEMBER,8))
                .build();

        Empleado emp8 = Empleado.builder()
                .nombre("Eva")
                .primerApellido("Cornide")
                .segundoApellido("Machado")
                .genero(Genero.FEMENINO)
                .fechaNacimiento(LocalDate.of(1990, Month.MAY, 18))
                .dpto(Dpto.INFORMATICA)
                .salario(new BigDecimal(3500.50))
                .fechaAlta(LocalDate.of(2015, Month.SEPTEMBER,22))
                .build();

        Empleado emp9 = Empleado.builder()
                .nombre("Alberto")
                .primerApellido("Gonzalez")
                .segundoApellido("Sánchez")
                .genero(Genero.MASCULINO)
                .fechaNacimiento(LocalDate.of(1990, Month.FEBRUARY, 14))
                .dpto(Dpto.FINANZAS)
                .salario(new BigDecimal(2600.50))
                .fechaAlta(LocalDate.of(2008, Month.SEPTEMBER,8))
                .build();

        Empleado emp10 = Empleado.builder()
                .nombre("Javier")
                .primerApellido("Gonzalez")
                .segundoApellido("Sanchez")
                .genero(Genero.MASCULINO)
                .fechaNacimiento(LocalDate.of(1995, Month.MAY, 20))
                .dpto(Dpto.RRHH)
                .salario(new BigDecimal(3500.50))
                .fechaAlta(LocalDate.of(2015, Month.SEPTEMBER,22))
                .build();

        Estudiante estud1 = Estudiante.builder()
                .nombre("Alex Eduardo")
                .primerApellido("Pillicita")
                .segundoApellido("ChangoLuisa")
                .genero(Genero.MASCULINO)
                .fechaNacimiento(LocalDate.of(1991, Month.MAY, 25))
                .totalAsignaturas(10)
                .facultad(Facultad.INGENIERIA)
                .fechaAltaFacultad(LocalDate.of(2020, Month.JANUARY,6))
                .build();

        listadoGenerico = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6, emp7, emp8, emp9, emp10, estud1);

        // Llamada al método
        Map<Genero, List<Empleado>> agrupadosPorGenero = agruparPorGenero(listadoGenerico);

        // Ejemplo para imprimir el resultado
        agrupadosPorGenero.forEach((genero, lista) -> {
            System.out.println("Género: " + genero + " (Cantidad: " + lista.size() + ")");
            lista.forEach(e -> System.out.println(" - " + e.getNombre()));
        });

        // Llamada
        Map<Dpto, Map<Genero, List<Empleado>>> agrupados = agruparPorDptoYGenero(listadoGenerico);

// Impresión con formato
        agrupados.forEach((dpto, porGenero) -> {
            System.out.println("\nDEPARTAMENTO: " + dpto);
            porGenero.forEach((genero, empleados) -> {
                System.out.println("  └─ Género: " + genero + " (" + empleados.size() + ")");
                empleados.forEach(e -> System.out.println("     - " + e.getNombre()));
            });
        });

    }

    /**
     * Agrupar una lista de empleados por su género.
     */
    public static Map<Genero, List<Empleado>> agruparPorGenero(List<Persona> personas) {
        return personas.stream()
                .filter(p -> p instanceof Empleado) // Solo nos interesan empleados
                .map(p -> (Empleado) p)             // Convertimos de Persona a Empleado
                .collect(Collectors.groupingBy(Empleado::getGenero));
    }

    /**
     * Agrupar una lista de empleados por Dpto y Genero.
     */
    public static Map<Dpto, Map<Genero, List<Empleado>>> agruparPorDptoYGenero(List<Persona> personas) {
        return personas.stream()
                .filter(p -> p instanceof Empleado)
                .map(p -> (Empleado) p)
                .collect(Collectors.groupingBy(
                        Empleado::getDpto, // Primer nivel: Departamento
                        Collectors.groupingBy(Empleado::getGenero) // Segundo nivel: Género
                ));
    }
//Cuando se recorre una lista del mismo tipo de los elementos del valor el Collectors.toList() sobra;
//    public static Map<Genero, List<Empleado>> agruparPorGenero(List<Empleado> empleados) {
//        return empleados.stream()
//                .collect(Collectors.groupingBy(empleado -> empleado.getGenero(),
//                        Collectors.toList()));
//    }
}

package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;
import java.util.*;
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
                .nombre("Francisca")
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

        /*
        Llamada al método
         */
        Map<Genero, List<Empleado>> agrupadosPorGenero = agruparPorGenero(listadoGenerico);

        // Imprimir
        agrupadosPorGenero.forEach((genero, lista) -> {
            System.out.println("Género: " + genero + " (Cantidad: " + lista.size() + ")");
            lista.forEach(e -> System.out.println(" - " + e.getNombre()));
        });

        /*
        Llamada al método
         */
        Map<Dpto, Map<Genero, List<Empleado>>> agrupados = agruparPorDptoYGenero(listadoGenerico);

        // Impresión con formato
        agrupados.forEach((dpto, porGenero) -> {
            System.out.println("\nDEPARTAMENTO: " + dpto);
            porGenero.forEach((genero, empleados) -> {
                System.out.println(" Género: " + genero + " (" + empleados.size() + ")");
                empleados.forEach(e -> System.out.println("     - " + e.getNombre()));
            });
        });

        /*
        Llamada al método
         */
        Map<Genero, Set<String>> nombresMap = nombresPropios(listadoGenerico);

        //Imprimimos
        System.out.println("=== NOMBRES ÚNICOS POR GÉNERO ===");
        nombresMap.forEach((genero, nombres) -> {
            System.out.println("\nGénero: " + genero);
            // Unimos los nombres con comas para que se vea bonito
            String nombresJuntos = String.join(", ", nombres);
            System.out.println(" " + nombresJuntos);
        });

        /*
        Llamada al método
         */
        Map<Long, String> mapaEdades = nombresPorEdad(listadoGenerico);

        //Imprimimos
        mapaEdades.forEach((edad, nombres) ->
                System.out.println("Edad: " + edad + " -> " + nombres)
        );

        /*
        Llamada al método
         */
        Map<LocalDate, Double> promedios = salarioPromedioMujeresPorFechaAlta(listadoGenerico);

        System.out.println("=== SALARIO PROMEDIO MUJERES POR FECHA ALTA ===");
        promedios.forEach((fecha, promedio) ->
                System.out.printf("Fecha: %s | Salario Medio: %.2f€%n", fecha, promedio)
        );

        /**
         * Recorremos un mapa con for-each y entrySet()
         */
        for (Map.Entry<LocalDate, Double> entrada : promedios.entrySet()) {
            LocalDate fecha = entrada.getKey();
            Double salario = entrada.getValue();
            System.out.println(fecha + " -> " + salario);
        }

        for (Map.Entry<Dpto, Map<Genero, List<Empleado>>> entry1 : agrupados.entrySet()){
            Dpto clave1 = entry1.getKey();

            Map<Genero, List<Empleado>> valor1 = entry1.getValue();
            for(Map.Entry<Genero, List<Empleado>> entry2 : valor1.entrySet()){
                Genero clave2 = entry2.getKey();
                List<Empleado> empleados = entry2.getValue();

                System.out.println("Del Departamento: " + clave1 + "y dell genero "+ clave2);
                System.out.println("Los empleados, ordenados por antiguedad: ");

                // Ordenamos la lista antes de recorrerla
                // Esto usa el compareTo que definimos en la clase Empleado
                Collections.sort(empleados);

                // Recorremos la lista ya ordenada
                for (Empleado e : empleados) {
                    System.out.println(" - [" + e.getFechaAlta() + "] " + e.getNombre());
                }
            }
        }

        // Imprimimos ell resultado del metodo
        imprimirConStreams(agrupados);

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

    /**
     * Obtener una colección que agrupe nombre de empleados por genero.
     */
    public static Map<Genero, Set<String>> nombresPropios(List<Persona> personas) {
        return personas.stream()
                .filter(p -> p instanceof Empleado)
                .map(p -> (Empleado) p)
                .collect(Collectors.groupingBy(
                        Empleado::getGenero,
                        Collectors.mapping(Empleado::getNombre,
                        Collectors.toSet()
                        )
                ));
    }

    /**
     * Obtener una colección que agrupe nombres de empleados separados por coma, por edad del empleado.
     */
    public static Map<Long, String> nombresPorEdad(List<Persona> personas) {
        return personas.stream()
                .filter(p -> p instanceof Empleado)
                .map(p -> (Empleado) p)
                .collect(Collectors.groupingBy(
                        // 1. La Clave: Cálculo de la edad
                        empleado -> ChronoUnit.YEARS.between(empleado.getFechaNacimiento(), LocalDate.now()),
                        // 2. El Valor: Mapeamos a nombre y unimos con comas
                        Collectors.mapping(
                                Empleado::getNombre,
                                Collectors.joining(", ")
                        )
                ));
    }

    /**
     * Obtener una colección que agrupe salario promedio por fecha de alta, solamente para los empleados mujer
     */
    public static Map<LocalDate, Double> salarioPromedioMujeresPorFechaAlta(List<Persona> personas) {
        return personas.stream()
                .filter(p -> p instanceof Empleado emp && emp.getGenero().equals(Genero.FEMENINO))
                .map(p -> (Empleado) p)
                .collect(Collectors.groupingBy(
                        Empleado::getFechaAlta,                                                         // Agrupamos por la fecha de alta
                        Collectors.averagingDouble(emp -> emp.getSalario().doubleValue())      // Calculamos el promedio
                ));
    }

    /**
     * Recorremos el mapa  de empleados por genero y departamento pero esta vez con Operaciones de agregado
     */
    public static void imprimirConStreams(Map<Dpto, Map<Genero, List<Empleado>>> mapa) {
        mapa.forEach((dpto, porGenero) -> {
            System.out.println("\nDepartamento: " + dpto);

            porGenero.forEach((genero, empleados) -> {
                System.out.println("  Género: " + genero);
                System.out.println("  Los empleados, ordenados por antigüedad:");

                empleados.stream()
                        .sorted()                       // Usa el compareTo de la clase Empleado (antigüedad)
                        .forEach(e -> System.out.println("    - [" + e.getFechaAlta() + "] " + e.getNombre()));
            });
        });
    }
//Cuando se recorre una lista del mismo tipo de los elementos del valor el Collectors.toList() sobra;
//    public static Map<Genero, List<Empleado>> agruparPorGenero(List<Empleado> empleados) {
//        return empleados.stream()
//                .collect(Collectors.groupingBy(empleado -> empleado.getGenero(),
//                        Collectors.toList()));
//    }
}

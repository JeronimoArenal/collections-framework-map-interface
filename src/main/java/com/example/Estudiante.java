package com.example;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor
@ToString(callSuper = true)
@SuperBuilder
public class Estudiante extends Persona{
    private Facultad facultad;
    private int totalAsignaturas;
    private LocalDate fechaAltaFacultad;
}

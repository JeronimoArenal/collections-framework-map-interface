package com.example;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder
public class Empleado extends Persona{

    private Dpto dpto;
    private BigDecimal salario;
    private LocalDate fechaAlta;
}

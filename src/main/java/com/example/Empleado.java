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
public class Empleado extends Persona implements Comparable<Empleado>{

    private Dpto dpto;
    private BigDecimal salario;
    private LocalDate fechaAlta;

    @Override
    public int compareTo(Empleado emp) {
        return this.fechaAlta.compareTo(emp.getFechaAlta());
    }
}

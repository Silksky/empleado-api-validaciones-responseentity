package com.duocuc.empleado.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Empleado {
    @NotBlank
    private String nombre;

    @Positive
    private int idEmpleado;

    @Positive
    private int run;

    @NotBlank
    private String dv;

    @NotBlank
    private String departamento;

    @NotBlank
    private String cargo;

    @Positive
    private int salario;



}

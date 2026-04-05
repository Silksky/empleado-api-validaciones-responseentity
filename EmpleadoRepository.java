package com.duocuc.empleado.repository;


import com.duocuc.empleado.model.Empleado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmpleadoRepository {

    private List<Empleado> listaEmpleados = new ArrayList<>();

    //CREATE
    public Empleado crearEmpleado(Empleado empleado) {
       listaEmpleados.add(empleado);
       return empleado;
    }

    //READ
    public List<Empleado> listarEmpleados() {
        return listaEmpleados;
    }

    //SEARCH BY
    public Empleado buscarPorId(@Positive int idEmpleado) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getIdEmpleado() == idEmpleado) {
                return empleado;
            }
        }return null;
    }

    //UPDATE
    public Empleado actualizarEmpleado(int idEmpleado, Empleado datosNuevos) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getIdEmpleado() == idEmpleado) {
                empleado.setNombre(datosNuevos.getNombre());
                empleado.setRun(datosNuevos.getRun());
                empleado.setDv(datosNuevos.getDv());
                empleado.setDepartamento(datosNuevos.getDepartamento());
                empleado.setCargo(datosNuevos.getCargo());
                empleado.setSalario(datosNuevos.getSalario());
                return empleado;
            }
        }return null;
    }

    //DELETE
    public boolean eliminarEmpleado(@Positive int idEmpleado) {
        if (idEmpleado <= 0) {
            return false;
        }return listaEmpleados.removeIf(empleado -> empleado.getIdEmpleado() == idEmpleado);
    }

    //SEARCH BY RUT
    public Empleado buscarPorRun(@Positive int run) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getRun() == run) {
                return empleado;
            }
        }return null;
    }

    //SEARCH BY NAME
    public Empleado buscarPorNombre(String nombre) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getNombre().equals(nombre)) {
                return empleado;
            }
        }return null;
    }

    public List<Empleado> listarPorDepartamento(String departamento) {
        List<Empleado> empleadoDepartamento = new ArrayList<>();
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getDepartamento().equals(departamento)) {
                empleadoDepartamento.add(empleado);
            }
        }return empleadoDepartamento;
    }

    public List<Empleado> listarPorCargo(String cargo) {
        List<Empleado> empleadoCargo = new ArrayList<>();
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getCargo().equals(cargo)) {
                empleadoCargo.add(empleado);
            }
        }return empleadoCargo;
    }

    public boolean actualizarCargo(int idEmpleado, String nuevoCargo) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getIdEmpleado() == idEmpleado) {
                empleado.setCargo(nuevoCargo);
                return true;
            }
        }return false;
    }

    public Empleado asignarDepartamento(int idEmpleado, String nuevoDepartamento) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getIdEmpleado() == idEmpleado) {
                empleado.setDepartamento(nuevoDepartamento);
                return empleado;
            }
        }return null;
    }
}
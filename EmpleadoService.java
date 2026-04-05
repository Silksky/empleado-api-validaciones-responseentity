package com.duocuc.empleado.service;


import com.duocuc.empleado.model.Empleado;
import com.duocuc.empleado.repository.EmpleadoRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    //CREATE
    public Empleado crearEmpleado(Empleado empleado){
       return empleadoRepository.crearEmpleado(empleado);
    }


    //READ
    public List<Empleado> listarEmpleados(){
        return empleadoRepository.listarEmpleados();
    }


    //READ BY
    public Empleado buscarEmpleadoPorId(int idEmpleado){
        return empleadoRepository.buscarPorId(idEmpleado);
    }


    //UPDATE
    public Empleado actualizarEmpleado( int idEmpleado,@NotNull Empleado empleado) {
        return empleadoRepository.actualizarEmpleado(idEmpleado, empleado);
    }


    //DELETE
    public boolean eliminarEmpleado( int idEmpleado){
        return empleadoRepository.eliminarEmpleado(idEmpleado);
    }

    public Empleado buscarPorRun(int run){
        return empleadoRepository.buscarPorRun(run);
    }

    public Empleado buscarPorNombre(@NotBlank String nombre){
        return empleadoRepository.buscarPorNombre(nombre);
    }

    public List<Empleado> listarPorDepartamento (@NotBlank String departamento){
        return empleadoRepository.listarPorDepartamento(departamento);
    }

    public List<Empleado> listarPorCargo(@NotBlank String cargo){
        return empleadoRepository.listarPorCargo(cargo);
    }

    public boolean actualizarCargo(@NotNull int idEmpleado,@NotBlank String nuevoCargo){
        return empleadoRepository.actualizarCargo(idEmpleado, nuevoCargo);
    }

    public Empleado asignarDepartamento(int idEmpleado,@NotBlank String nuevoDepartamento) {
        return empleadoRepository.asignarDepartamento(idEmpleado, nuevoDepartamento);
    }
}

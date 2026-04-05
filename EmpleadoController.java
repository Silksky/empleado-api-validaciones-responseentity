package com.duocuc.empleado.controller;


import com.duocuc.empleado.model.Empleado;
import com.duocuc.empleado.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/empleado")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    //CREATE
    @PostMapping
    public ResponseEntity<Empleado> crearEmpleado(@RequestBody Empleado empleado){
         Empleado empleadoCre = empleadoService.crearEmpleado(empleado);
        if(empleadoCre == null){
            return ResponseEntity.notFound().build();
        }return ResponseEntity.ok(empleadoCre);
    }

    //READ
    @GetMapping
    public List<Empleado> listarEmpleados(){
        return empleadoService.listarEmpleados();
    }

    //SEARCH BY
    @GetMapping("/buscarPorId/{idEmpleado}")
    public ResponseEntity<Empleado> buscarEmpleadoPorId(@PathVariable int idEmpleado){
       Empleado empleado = empleadoService.buscarEmpleadoPorId(idEmpleado);
       if (empleado == null){
           return ResponseEntity.notFound().build();
       }return ResponseEntity.ok(empleado);
    }

    //UPDATE
    @PutMapping("/actualizarEmpleado/{idEmpleado}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable int idEmpleado, @RequestBody Empleado empleado) {
        Empleado empleadoAct = empleadoService.actualizarEmpleado(idEmpleado, empleado);
        if (empleadoAct == null){
            return ResponseEntity.notFound().build();
        } return ResponseEntity.ok(empleadoAct);
    }

    //DELETE
    @DeleteMapping("/eliminarEmpleado/{idEmpleado}")
    public ResponseEntity<Boolean> eliminarEmpleado(@PathVariable int idEmpleado){
        boolean empleadoEli = empleadoService.eliminarEmpleado(idEmpleado);
        if(!empleadoEli){
            return ResponseEntity.notFound().build();
        }return  ResponseEntity.noContent().build();
    }

    @GetMapping("/buscarPorRun/{run}")
    public ResponseEntity<Empleado> buscarPorRun(@PathVariable int run){
        Empleado empleadoRun = empleadoService.buscarPorRun(run);
            if (empleadoRun == null){
                return ResponseEntity.notFound().build();
            }return ResponseEntity.ok(empleadoRun);
        }


    @GetMapping("/buscarPorNombre/{nombre}")
    public ResponseEntity<Empleado> buscarPorNombre(@PathVariable String nombre){
        Empleado empleadoNombre = empleadoService.buscarPorNombre(nombre);
        if (empleadoNombre == null){
            return ResponseEntity.notFound().build();
        }return ResponseEntity.ok(empleadoNombre);
    }

    @GetMapping("/listarPorDepartamento/{departamento}")
    public List<Empleado> listarPorDepartamento (@PathVariable String departamento){
        return empleadoService.listarPorDepartamento(departamento);
    }

    @GetMapping("/listarPorCargo/{cargo}")
    public List<Empleado> listarPorCargo(@PathVariable String cargo){
        return empleadoService.listarPorCargo(cargo);
    }

    @PatchMapping("/actualizarCargo/{idEmpleado}/{nuevoCargo}")
    public ResponseEntity<Boolean> actualizarCargo(@PathVariable int idEmpleado,@PathVariable String nuevoCargo){
        boolean actCargo = empleadoService.actualizarCargo(idEmpleado,nuevoCargo);
        if (!actCargo){
            return ResponseEntity.notFound().build();
        }return ResponseEntity.ok().build();
    }
    @PatchMapping("/asignarDepartamento/{idEmpleado}/{nuevoDepartamento}")
    public ResponseEntity<Empleado> asignarDepartamento(@PathVariable int idEmpleado,@PathVariable String nuevoDepartamento) {
        Empleado asigDep = empleadoService.asignarDepartamento(idEmpleado, nuevoDepartamento);
        if (asigDep ==null){
            return ResponseEntity.notFound().build();
        }return ResponseEntity.ok(asigDep);
    }
}

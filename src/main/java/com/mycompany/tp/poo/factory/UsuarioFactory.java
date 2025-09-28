/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp.poo.factory;
import com.mycompany.tp.poo.models.Empleado;
/**
 *
 * @author Emanuel
 */
public class UsuarioFactory {
    
    public static Empleado crearEmpleado(String nombre, String puesto, String area, Double salario){
        if(salario == null){
            return Empleado.builder()
                .wNombre(nombre)
                .wPuesto(puesto)
                .wArea(area)
                .build();
        } else {
            return Empleado.builder()
                .wNombre(nombre)
                .wPuesto(puesto)
                .wArea(area)
                .wSalario(salario)
                .build();
        }
    }
    
    public static Empleado crearEmpleado(String nombre, String puesto){
        return Empleado.builder()
                .wNombre(nombre)
                .wPuesto(puesto)
                .build();
    }
    
    public static Empleado crearDesarrollador(String nombre, Double salario){
        return Empleado.builder()
                .wNombre(nombre)
                .wPuesto("Desarrollador")
                .wSalario(salario)
                .wArea("Desarrollo")
                .build();
    }
    
    public static Empleado crearDesarrollador(String nombre){
        return crearDesarrollador(nombre, 2000000.0);
    }
    
    public static Empleado crearAdministrativo (String nombre, Double salario){
        return Empleado.builder()
                .wNombre(nombre)
                .wPuesto("Administrativo")
                .wSalario(salario)
                .wArea("Administración")
                .build();
    }
    
    public static Empleado crearAdministrativo (String nombre){
        return crearAdministrativo(nombre, 1500000.0);
    }
}

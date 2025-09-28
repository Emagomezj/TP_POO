/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tp.poo;

import factory.UsuarioFactory;
import com.mycompany.tp.poo.models.Empleado;
/**
 *
 * @author Emanuel
 */
public class TPPOO {
    
    public static void main(String[] args) {
        System.out.println("\n\nLa siguiente prueba de funcionamiento del modelo con builder interno y factory fue automatizado con Deepseek, a quien le pedí que generara los test\n\n");
        System.out.println("=== PRUEBA DE USUARIO FACTORY ===\n");
        
        UsuarioFactory UsuarioFactory = new UsuarioFactory();
        
        System.out.println("1. EMPLEADO COMPLETO:");
        Empleado empleado1 = UsuarioFactory.crearEmpleado(
            "Carlos Mendoza", 
            "Gerente de Proyecto", 
            "TI", 
            3500000.0
        );
        System.out.println(empleado1);
        
        // ✅ 2. Crear empleado solo con nombre y puesto (valores por defecto)
        System.out.println("\n2. EMPLEADO BÁSICO:");
        Empleado empleado2 = UsuarioFactory.crearEmpleado(
            "Ana López", 
            "Asistente"
        );
        System.out.println(empleado2);
        
        // ✅ 3. Crear desarrollador con salario personalizado
        System.out.println("\n3. DESARROLLADOR CON SALARIO PERSONALIZADO:");
        Empleado desarrollador1 = UsuarioFactory.crearDesarrollador(
            "Pedro Ramirez", 
            2500000.0
        );
        System.out.println(desarrollador1);
        
        // ✅ 4. Crear desarrollador con salario por defecto
        System.out.println("\n4. DESARROLLADOR CON SALARIO POR DEFECTO:");
        Empleado desarrollador2 = UsuarioFactory.crearDesarrollador("María García");
        System.out.println(desarrollador2);
        
        // ✅ 5. Crear administrativo con salario personalizado
        System.out.println("\n5. ADMINISTRATIVO CON SALARIO PERSONALIZADO:");
        Empleado administrativo1 = UsuarioFactory.crearAdministrativo(
            "Laura Torres", 
            1700000.0
        );
        System.out.println(administrativo1);
        
        // ✅ 6. Crear administrativo con salario por defecto
        System.out.println("\n6. ADMINISTRATIVO CON SALARIO POR DEFECTO:");
        Empleado administrativo2 = UsuarioFactory.crearAdministrativo("Jorge Silva");
        System.out.println(administrativo2);
        
        // ✅ 7. Probar validaciones (esto lanzará excepción)
        System.out.println("\n7. PRUEBA DE VALIDACIONES:");
        try {
            Empleado empleadoInvalido = UsuarioFactory.crearEmpleado("", "Puesto");
            System.out.println(empleadoInvalido);
        } catch (Exception e) {
            System.out.println("❌ Error esperado: " + e.getMessage());
        }
        
        // ✅ 8. Mostrar estadísticas finales
        System.out.println("\n=== ESTADÍSTICAS ===");
        System.out.println("Total de empleados creados: " + Empleado.totalEmpleados);
        
        // Usar el método de instancia para mostrar total
        if (empleado1 != null) {
            empleado1.mostrarTotalEmpleados();
        }
        
        // ✅ 9. Probar diferentes combinaciones
        System.out.println("\n=== COMBINACIONES ADICIONALES ===");
        
        // Empleado con área específica pero salario por defecto
        Empleado especialista = UsuarioFactory.crearEmpleado(
            "Sofia Chen", 
            "Especialista en Datos", 
            "Analítica",
            null
        );
        System.out.println("Especialista: " + especialista);
    }
}

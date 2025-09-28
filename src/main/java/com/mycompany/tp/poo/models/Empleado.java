/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp.poo.models;
import com.mycompany.tp.poo.utils.Id_generator;

/**
 *
 * @author Emanuel
 */
public class Empleado {
    private String id;
    private String nombre;
    private String puesto;
    private String area;
    private Double salario;
    public static int totalEmpleados;
    
    public static class Builder {
        private String nombre;
        private String area = "N/A";
        private String puesto;
        private Double salario = 1500000.0; //Aca utilicé un valor hardcodeado pero lo mejor hubiera sido utilizar una variable de entorno o alguna variable global que permita que no esté hardcodeado y pueda ser modificada facilmente
        
        public Builder wNombre(String nombre){
            this.nombre = nombre;
            return this;
        }
        
        public Builder wPuesto(String puesto){
            this.puesto = puesto;
            return this;
        }
        
        public Builder wArea(String area){
            this.area = area;
            return this;
        }
        
        public Builder wSalario(Double salario){
            this.salario = salario;
            return this;
        }
        
        public Empleado build(){
            Id_generator generator = new Id_generator();
            String id = generator.generarId();
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new IllegalStateException("Asignarle un nombre es obligatorio");
            }
            if (puesto == null || puesto.trim().isEmpty()){
                throw new IllegalStateException("Asignarle un puesto es obligatorio");
            }
            if (salario < 0) {
                throw new IllegalStateException("El salario no puede ser negativo");           
            }
            return new Empleado(id, nombre, puesto ,area, salario);
        }
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    private Empleado(String id, String nombre, String puesto ,String area, 
                    double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.area = area;
        this.salario = salario;
        totalEmpleados ++;
    }
    
    public String getId(){
        return this.id;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public String getArea(){
        return this.area;
    }
    public Double getSalario(){
        return this.salario;
    }
    public void mostrarTotalEmpleados(){
        System.out.println("Hay "+totalEmpleados+" en la empresa");
    }
    
    @Override
    public String toString() {
        return String.format(
            "Empleado[ID: %s | Nombre: %s | Área: %s | Salario: $%.2f]",
            id, nombre, area, salario
        );
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp.poo.utils;
import java.util.UUID;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author Emanuel
 */
public class Id_generator {
    
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
    
    public static String generarId(){
        
        String timestamp = LocalDateTime.now().format(formatter);
        String uuid = UUID.randomUUID().toString();
        return uuid +"_"+ timestamp;
    }
}

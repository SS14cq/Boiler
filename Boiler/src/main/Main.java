/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import boiler.Boiler;

/**
 *
 * @author Estudiantes
 */
public class Main {
    public static void main(String[]args){
        Boiler boiler = Boiler.getInstance();
        
        boiler.fillBoiler();
        boiler.onResistance();
        boiler.merge();
        boiler.offResistance();
        boiler.emptyBoiler();
        
    }
}

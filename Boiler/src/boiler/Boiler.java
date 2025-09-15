package boiler;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Estudiantes
 */
public class Boiler {
    private boolean isEmpty;
    private boolean isResistanceOn;
    
    private static Boiler instance;
    
    private Boiler(){ 
        isEmpty = true;
        isResistanceOn = false;
    }
    
    public static Boiler getInstance(){
        if (instance == null){
            instance = new Boiler();
        }
        return instance;
    }
    
    //llenar el boiler
    public void fillBoiler(){
        if (isEmpty && !isResistanceOn){
            isEmpty = false;
            System.out.println("Boiler lleno con la mezcla de chocoloate "
                    + "y leche");
        }else{
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
            System.out.println("El boiler no se puede llenar ya que ya está"
                    + " lleno o encendido");
        }
    }
    
    //enender la resistencia
    
    public void onResistance(){
        if(!isEmpty && !isResistanceOn){
            isResistanceOn = true;
            System.out.println("Resistencia encendida");
        }else{
            System.out.println("No se puede encender la resistencia");
        }
    }
    
    //mezclar
    
    public void merge(){
        if(!isEmpty && isResistanceOn){
            System.out.println("Inicio proceso de mezcla del chocolate y la leche");
        }else{
            System.out.println("No se puede iniciar el proceso de mezcla,"
                    + "por favor llenar el boiler y prender la resistencia ");
        }
    }
    
    //apagar la resistenia
    
    public void offResistance(){
        if(isResistanceOn){
            isResistanceOn = false;
            System.out.println("La resistencia se ha apagado");
        }else{
            System.out.println("No se ha podiddo apagar la resistencia");
        }
    }
    
   //vaciar el boler
    
    public void emptyBoiler(){
        if(!isEmpty && !isResistanceOn){
            isEmpty = true;
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
            System.out.println("Boiler vacío");
        }else{
            System.out.println("El boiler no se ha podido vaciar");
        }
    }
}

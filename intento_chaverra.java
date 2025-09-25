/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lim_intentos;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;
public class LimitesDeIntentos {
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        Scanner sc = new Scanner(System.in);
        
        System.out.println ("Bienvenido docent");
        System.out.println ("Ingresa para entrarr");
        
        

        String use = "Profesor";
        String pass = "2025";
        Boolean entro = false;
        
      
        
        for(int i = 1; i <= 3; i++){
           
           System.out.print("Ingres el usuario");
           String UserIn = sc.nextLine();

           System.out.println("Ingresaa El Contrasea");
           String PassIn = sc.nextLine();
           
              
                   
           
           if (UserIn.equals(Use) && PassIn.equals(pass)) {
               System.out.println ("Bienvvenido isted profe a el sistema");
               entro = true;
               break;
                     
           }
           else {
              System.out.println("Datos malos, intenta otravez"); 
              
           }
        }
        if (!entro){
            System.out.println("Supero los intent,vuleva luego");
            sc.close();
        }
        
        
        
        
    }
    
}

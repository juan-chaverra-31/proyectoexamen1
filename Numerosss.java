/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nume;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;
public class Numerp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc = new Scanner(System.in);
    
    System.out.println ("infresa el numerito que quiera");
    int numeroo =  sc.nextInt();
    
    int sumu = 0 ;
    for (int i = 1 ; i < numeroo ; i++){
        
            if (numeroo % i == 0 ){
              sumu  += i;
            }
        
         }
          if (sumu == numeroo){
          System.out.println ( numeroo + "  es un numro perfecto"); 
                
            }  
            else{
            
            System.out.println ( numeroo + "  no es un numero perfect");
       } 
    
    
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Scanner;

public class Numeritos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int max = 0;
        int min = 0;
        int suma = 0; 

  System.out.println("pon 5 numeros rapidos xfavor:");

        for (int i = 0; i < 5; i++) {
            int n = sc.nextInt();

            if (i == 0) { 
                mayor = n;
                menor = n;
            }
            if (n > mayor) mayor = n;
            if (n < menor) menor = n;

            tot += n;
        }

        double prom = tot / 5.0;

        System.out.println("el mas grandee: " + mayor);
        System.out.println("el mas chicooo: " + menor);
        System.out.println("promedito: " + prom);

    }
}

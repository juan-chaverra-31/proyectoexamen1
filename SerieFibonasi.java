package fibochave;

import java.util.Scanner;

public class SerieFiboChave {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("digite la cantida de numeros que qiere ver");
        int num = sc.nextInt();

        int a = 0;
        int b = 1;

        for (int i = 0; i <= num; i++) {
            System.out.println(a + " "); 
            int suma = a + b;
            a = b;
            b = suma;
        }

        System.out.println("termino la serie fibonasi :)");

        sc.close();
    }
}

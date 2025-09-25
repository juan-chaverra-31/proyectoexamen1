import java.util.Scanner;

public class Factos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escrib un nmero para sacar factorial: ");
        int n = sc.nextInt();

        int factos = 1; 

        for (int i = 1; i <= n; i++) {
            factos = factos * i;
        }

        System.out.println("l factorial de " + n + " es: " + factos);
        
    }
}

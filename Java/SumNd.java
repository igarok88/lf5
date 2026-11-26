
import java.util.Scanner;

public class SumNd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Geben Sie eine pos. ganze Zahl ein (n): ");

        double zahl = sc.nextDouble();

        double ergebniss = 0; 

        double i = 0;

        while (i < zahl) {

            i++;
            
            ergebniss += 1/i;

        }

        System.out.println("Summe ist: " + ergebniss);
        
        System.out.println("Programmende SumNd");

        sc.close();

    }

}
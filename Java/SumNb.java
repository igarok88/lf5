
import java.util.Scanner;

public class SumNb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Geben Sie eine pos. ganze Zahl ein (n): ");

        int zahl = sc.nextInt();

        int ergebniss = 0; 

        int i = 0;

        while (i < zahl) {

            i++;

            if (i%2 == 0){
                continue;
            }
            
            ergebniss += i*i;

        }

        System.out.println("Summe ist: " + ergebniss);
        
        System.out.println("Programmende SumNb");

        sc.close();

    }

}
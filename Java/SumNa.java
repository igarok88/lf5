import java.util.Scanner;

public class SumNa {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Geben Sie eine pos. ganze Zahl ein (n): ");

            int zahl = sc.nextInt();

            int ergebniss = 0; 

            int i = 0;

            while (i < zahl) {

                i++;
                
                ergebniss += i*i;

            }

            System.out.println("Summe ist: " + ergebniss);
            
            System.out.println("Programmende SumNa");

            sc.close();

        }

}
import java.util.Scanner;

public class BubbleSort {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Geben Sie bitte AnzahlElemente ein: ");

        int anzahlElemente = sc.nextInt();

        System.out.println("Geben Sie bitte ZahlenFeld ein: ");

        int[] zahlenFeld;

        int i;

        boolean tausch;

        i = anzahlElemente - 1;

        
        do {

            tausch = false;

            for (int j = 0; 1 < i ; j++){

                if(zahlenFeld[j - 1] > zahlenFeld[j]) {
                    
                }

            }

            i--;


        } while (i > 0);

        

        sc.close();

    }
    
}

import java.util.Scanner;

public class Struktogramm {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Eingabe Umsatz: ");

        double umsatz = sc.nextDouble();
        
        double rabatt = 0;

        if(umsatz > 100){

            if(umsatz > 500){

                rabatt = umsatz * 10/100;

            } else {

                rabatt = umsatz * 5/100;

            }
        }

        double rechnungsbetrag = umsatz - rabatt;

        System.out.println("Rechnungsbetrag ist: " + rechnungsbetrag);

        sc.close();

    }
}

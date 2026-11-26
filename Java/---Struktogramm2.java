import java.util.Scanner;

public class Struktogramm2 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Lese eine Zahl 'jahr' ein: ");

        double jahr = sc.nextDouble();
        
        if(jahr%4 == 0){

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


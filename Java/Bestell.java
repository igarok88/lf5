import java.util.Scanner;

public class Bestell {
    public static void main(String[] var0) {
         Scanner sc = new Scanner(System.in);


            System.out.println("Bitte Bestellwert eingeben");
            Double price = sc.nextDouble();

            if (price < 200) {
                price = price + 5.5;
            }

            System.out.println("Rechnungbertag ist " + price + "EUR");
            
        sc.close();
    
   }
}

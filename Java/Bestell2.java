import java.util.Scanner;

public class Bestell2 {
    public static void main(String[] var0) {
         Scanner sc = new Scanner(System.in);


            System.out.println("Bitte Bestellwert eingeben");
            Double price = sc.nextDouble();

            if (price < 100) {
                price = price + 5.5;
            } else if (price > 100 && price < 200) {
                price = price + 3;
            }

            System.out.println("Rechnungbertag ist " + price + "EUR");
            
        sc.close();
    
   }
}

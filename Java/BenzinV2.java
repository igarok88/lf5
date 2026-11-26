// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class BenzinV2 {
    public static void main(String[] var0) {
     Scanner sc = new Scanner(System.in);


            System.out.println("Bitte gefahrene Kilometer eingeben");
            Double km = sc.nextDouble();

            if (km == 0 | km == null) {
                System.out.println("Ungültige Strecke eingegeben.");
            } else {
                System.out.println("Bitte die Menge des verbrauchten Kraftstoffen eingeben");
                Double kraftstoff = sc.nextDouble();

                Double verbrauch = (kraftstoff * 100) / km;

                System.out.println("Durchschnittsverbrauch ist: " + verbrauch);

            }

            System.out.println("Programmende BenzinV2.");

        sc.close();
   }
}
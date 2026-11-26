
// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class LinGl {
   public LinGl() {
   }

   public static void main(String[] var0) {
     Scanner sc = new Scanner(System.in);

            System.out.println("ax + b = 0");

            System.out.println("Bitte Zahl 'a' eingeben");
            Double a = sc.nextDouble();

            System.out.println("Bitte Zahl 'b' eingeben");
            Double b = sc.nextDouble();

            if (a == 0) {
                System.out.println("Eine Division durch null ist nicht erlaubt.");
            } else {
                Integer x = (int) (-b / a);

                System.out.println("Lösung: " + x);
            }

            

            System.out.println("Programmende LinGl.");

        sc.close();
   }
}
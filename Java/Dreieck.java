import java.util.Scanner;

public class Dreieck {
    public static void main(String[] var0) {
         Scanner sc = new Scanner(System.in);


            System.out.println("Bitte Seite 'a' eingeben");
            Double sideA = sc.nextDouble();

            System.out.println("Bitte Seite 'b' eingeben");
            Double sideB = sc.nextDouble();

            System.out.println("Bitte Seite 'c' eingeben");
            Double sideC = sc.nextDouble();

            if (
                sideA + sideB > sideC && 
                sideA + sideC > sideB && 
                sideB + sideC > sideA
            ) {
                System.out.println("Das Dreieck ist konstruierbar");
            } else {
                System.out.println("Das Dreieck ist nicht konstruierbar");

            }
            
        sc.close();
    
   }
}
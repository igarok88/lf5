import java.util.Scanner;

public class ScannerAufgabe {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Bitte Name eingeben");
            String name = sc.next();

            System.out.println("Bitte Alter eingeben");
            Integer alter = sc.nextInt();

            System.out.println("Bitte Glückszahl eingeben");
            Double glückszahl = sc.nextDouble();

            System.out.println("Name: " + name);
            System.out.println("Alter: " + alter);
            System.out.println("Glückszahl: " + glückszahl);

            sc.close();

        }

}
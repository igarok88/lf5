import java.util.Scanner;

public class NotenZeugnis {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Anzahl der Schüler: ");

        int schuelerAnzahl = sc.nextInt();

        double[][] array = new double[schuelerAnzahl][];

        for (int i = 0; i < schuelerAnzahl; i++){

            System.out.print((i+1) + ". Schueler, wie viel Noten: ");

            int notenAnzahl = sc.nextInt();

            array[i] = new double [notenAnzahl];

            double notenInsgesamt = 0;

            for (int j = 0; j < notenAnzahl; j++){

                System.out.print((j+1) + ". Note: ");

                double note = sc.nextDouble();

                notenInsgesamt += note;

            }

            double notenDurchschnitt = notenInsgesamt/notenAnzahl;

            System.out.println((i+1) + ". Schueler: Note: " + notenDurchschnitt);

        }

        sc.close();

        System.out.print("Programmende NotenZeugnis");


    }
    
}

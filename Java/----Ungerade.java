import java.util.Scanner;

public class Ungerade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Untere Grenze: ");

        double untereGrenze = sc.nextDouble();        

        System.out.println("Obere Grenze: ");

        double obereGrenze = sc.nextDouble();

        int[] arr; 

        double i = 0;

        double current = untereGrenze + 1;

        double differenz = obereGrenze - untereGrenze;

        do {
            

            if (current%2 == 0){
                break;
            }

            System.out.println(untereGrenze);
        
            current++;
            i++;
        }
        while (i < differenz); 


        System.out.println("Ungerade Zahlen die zwischen: " + untereGrenze + " und " + obereGrenze + " liegen:");
        
        System.out.println("Programmende Ungerade");

        sc.close();

    }

}
import java.util.Random;
import java.util.Scanner;

public class DoWhile {
    public static void main (String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int raten;
        int zufallszahl = random.nextInt(0, 101);
        int versuche = 1;

        System.out.print("Gib eine Zahl von 0 bis 100 ein! ");
        raten = scanner.nextInt();

        do{
            if (raten > zufallszahl) {
                System.out.print("Du hast falsch geraten. Gib eine kleinere Zahl ein! ");
                raten = scanner.nextInt();
                versuche +=1;
            }
            else if (raten < zufallszahl){
                System.out.print("Du hast falsch geraten. Gib eine größere Zahl ein! ");
                raten = scanner.nextInt();
                versuche +=1;
            }
            if (raten == zufallszahl) {
                System.out.println("Richtig! Versuche: "+versuche);
            }
        } while (raten != zufallszahl);

        scanner.close();

    }
}

import java.util.Scanner;

public class switchesAura {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Taschenrechner ohne Aura ===");
        System.out.println("1-Addition");
        System.out.println("2-Subtraktion");
        System.out.println("3-Multiplikation");
        System.out.println("4-Division");

        System.out.print("Wähle eine Option: ");
        int auswahl = scanner.nextInt();

        double nummer1;
        double nummer2;
        double ergebnis = 0;

        switch (auswahl) {
            case 1 -> {
                System.out.print("Gib die Nummer 1: ");
                nummer1 = scanner.nextDouble();
                System.out.print("Gib die Nummer 2: ");
                nummer2 = scanner.nextDouble();

                ergebnis = nummer1 + nummer2;
            }


            case 2 -> {
                System.out.print("Gib die Nummer 1: ");
                nummer1 = scanner.nextDouble();
                System.out.print("Gib die Nummer 2: ");
                nummer2 = scanner.nextDouble();

                ergebnis = nummer1 - nummer2;
            }

            case 3 -> {
                System.out.print("Gib die Nummer 1: ");
                nummer1 = scanner.nextDouble();
                System.out.print("Gib die Nummer 2: ");
                nummer2 = scanner.nextDouble();

                ergebnis = nummer1*nummer2;
            }


            case 4 -> {
                System.out.print("Gib die Nummer 1: ");
                nummer1 = scanner.nextDouble();
                System.out.print("Gib die Nummer 2: ");
                nummer2 = scanner.nextDouble();

                if (nummer2==0){
                    System.out.println("beep beep beep beep 🚔🚓👮");
                    return;
                }
                else {ergebnis = nummer1/nummer2;}
            }

            default -> {
                System.out.println("Ungültige Option!");
                System.out.println("Verarsch dich jetzt selbst und starte das Programm neu, ich mache jedenfalls kein WhileLoop");
                return;
            }




        }
        scanner.close();

        if (ergebnis == 0){
            System.out.println("Das Ergebnis ist null");
        }
        else {
            System.out.printf("Das Ergebnis ist %f", ergebnis);
        }

    }
}

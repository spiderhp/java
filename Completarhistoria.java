import java.util.Scanner;

public class Completarhistoria {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite um adjetivo: ");
        String adjetivo = scanner.nextLine();
        System.out.print("Digite um substantivo: ");
        String substantivo = scanner.nextLine();
        System.out.print("Digite um verbo: ");
        String verbo = scanner.nextLine();
        System.out.print("Digite outro substantivo: ");
        String substantivo2 = scanner.nextLine();
        System.out.print("Digite outro adjetivo: ");
        String adjetivo2 = scanner.nextLine();
        System.out.print("Digite mais um substantivo: ");
        String substantivo3 = scanner.nextLine();
        System.out.print("Digite outro verbo, dessa vez no gerúndio: ");
        String verbo2 = scanner.nextLine();

        scanner.close();
        System.out.println(" ");
        System.out.println("=========== pensamentos gulosos de maquina ===========");
        System.out.println(" ");

        System.out.println("Um " + adjetivo + " " +  substantivo + " decidiu " + verbo + ".");
        System.out.println("Ele foi até encontrar um "+ substantivo2 + " muito " + adjetivo2 + ".");
        System.out.println("No caminho, encontrou um " + substantivo3 + " que estava " + verbo2 + ".");




    }
}

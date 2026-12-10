import java.util.Scanner;

public class matimatica {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("PI =" +Math.PI);
        System.out.println("Número de Euler =" +Math.E);

        System.out.print("Digite um número guloso: ");
        double numero = scanner.nextDouble();
        System.out.print("Digite outro número guloso: ");
        double numero2 = scanner.nextDouble();


        scanner.close();

        System.out.println(numero + " elevado a " + numero2 + " é igual a " + Math.pow(numero, numero2));
        System.out.println(numero2 + " elevado a " + numero + " é igual a " + Math.pow(numero2, numero));

        System.out.println(" ");

        System.out.println("O valor absoluto de " +numero+ " é: " + Math.abs(numero));
        System.out.println("O valor absoluto de " +numero2+ " é: " + Math.abs(numero2));

        System.out.println(" ");

        System.out.println("A raiz quadrada de " +numero+ " é: " + Math.sqrt(numero));
        System.out.println("A raiz quadrada de " +numero2+ " é: " + Math.sqrt(numero2));

        System.out.println(" ");

        System.out.println("O arredondamento de "+numero+" é: " + Math.round(numero));
        System.out.println("O arredondamento de "+numero2+" é: " + Math.round(numero2));

        System.out.println(" ");

        System.out.println("O maior valor entre "+numero+" e "+numero2+" é: "+Math.max(numero, numero2));
        System.out.println("O menor valor entre "+numero+" e "+numero2+" é: "+Math.min(numero, numero2));

    }
}

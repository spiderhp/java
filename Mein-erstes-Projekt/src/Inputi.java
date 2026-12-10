import java.util.Scanner;

public class Inputi {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean isBoco = false;

        System.out.print("Qual teu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Quantos anos você tem? ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Você é bocó? [s/n] ");
        char bocozidadeCheck = scanner.nextLine().charAt(0);

        if (bocozidadeCheck == 's' || bocozidadeCheck == 'S') {
            isBoco = true;
        }
        else if (bocozidadeCheck == 'n' || bocozidadeCheck == 'N'){
            isBoco = false;
        }
        else {
            while (bocozidadeCheck != 's' && bocozidadeCheck != 'S' && bocozidadeCheck != 'n' && bocozidadeCheck != 'N'){
                System.out.println("Rexposta invalida, escreve [s/n] caramba");
                bocozidadeCheck = scanner.nextLine().charAt(0);

                if (bocozidadeCheck == 's' || bocozidadeCheck == 'S') {
                    isBoco = true;
                }
                else if (bocozidadeCheck == 'n' || bocozidadeCheck == 'N'){
                    isBoco = false;
                }
            }
        }

        scanner.close();
        System.out.println("======== maquina trabaiando para pensamentos ========");

        if (isBoco) {
            System.out.println("Voce é bocó, se chama " + nome + " e tem " + idade + " anos de idade");
        }
        else {
            System.out.println("Voce não é boco, se chama " + nome + " e tem " + idade + " anos de idade");
        }







    }
}

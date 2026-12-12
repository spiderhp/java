import java.util.Scanner;

public class juroscompostos {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        double capInicial;
        double taxaJuros;
        int vezesAplicado;
        int anos;
        double capFinal;


        System.out.print("Digite quanto você deseja investir: ");
        capInicial = scanner.nextDouble();

        System.out.print("Digite a taxa de juros (%): ");
        taxaJuros = scanner.nextDouble() / 100;

        System.out.print("Quantas vezes os juros são aplicados por ano?  ");
        vezesAplicado = scanner.nextInt();

        System.out.print("Por quantos anos? ");
        anos = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Deseja por alguma quantia extra? [s/n]: ");
        String resposta = scanner.nextLine().toLowerCase();

        while (resposta.isEmpty() || resposta.charAt(0) !='s' && resposta.charAt(0) != 'n') {
            System.out.println("Digite uma resposta válida.");
            System.out.print("Deseja por alguma quantia extra? [s/n]: ");
            resposta = scanner.nextLine().toLowerCase();
        }

        char porExtra = resposta.charAt(0);
        if (porExtra == 's') {
            System.out.print("Qual quantia deseja depositar mensalmente? ");
            double extra = scanner.nextDouble();
            scanner.nextLine();

            double taxaJurosMensal = taxaJuros/12;
            capFinal = capInicial*Math.pow((1+taxaJurosMensal),anos*12)+extra*((Math.pow(1+taxaJurosMensal,anos*12))-1)/taxaJurosMensal;
        }
        else{
            capFinal = capInicial * (Math.pow((1 + taxaJuros/vezesAplicado),vezesAplicado*anos));
        }


        scanner.close();
        System.out.printf("Capital final: %.2f",capFinal);

    }
}

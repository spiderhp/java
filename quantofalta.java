import java.util.Scanner;

public class quantofalta {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quanto dinheiro você tem atualmente? ");
        double quantiaAtual = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Em qual quantia você deseja chegar? ");
        double quantiaFinal = scanner.nextDouble();
        scanner.nextLine();

        double quantoFalta = quantiaFinal - quantiaAtual;
        double porcentagem = (quantiaAtual * 100) / quantiaFinal;

        if (quantiaAtual >= quantiaFinal) {
            System.out.println("Que troll é esse fi, falta nada");
        } else if (quantiaAtual == 0) {
            System.out.printf("Que troll é esse fi, se tu tem nada e quer %.2f falta %.2f", quantiaFinal, quantiaFinal);
        }
        else {
        System.out.printf("Se você tem %.2f e quer chegar em %.2f, você precisa de %.2f", quantiaAtual, quantiaFinal, quantoFalta);
        System.out.println("\n Progresso até então: " + Math.round(porcentagem) +"%");
        }
    }
}

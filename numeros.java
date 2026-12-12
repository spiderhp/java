import java.util.Scanner;

public class numeros {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu salario mensal: ");
        double salario = scanner.nextDouble();
        System.out.print("Digite seu bonus por gol: ");
        double bonusPerGoal = scanner.nextDouble();
        System.out.print("Quantos gols marcou: ");
        int gols = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Você recebeu alguma multa? [s/n]: ");
        char tomouMulta = scanner.nextLine().charAt(0);
        tomouMulta = Character.toLowerCase(tomouMulta);

        double multa = 0;

        // Verifica se tem resposta válida
        if (tomouMulta != 's' && tomouMulta != 'n') {
            while (tomouMulta != 's' && tomouMulta != 'n') {
                System.out.println("Digite uma resposta válida.");
                System.out.print("Você recebeu alguma multa? [s/n]: ");
                tomouMulta = scanner.nextLine().charAt(0);
                tomouMulta = Character.toLowerCase(tomouMulta);
            }
        }

        // Se a resposta for válida:
        if (tomouMulta == 's') {
            System.out.print("Informe o valor da multa: ");
            multa = scanner.nextDouble();
        }
        else if (tomouMulta == 'n') {/* serve pa nada isso so pa ficar mais legível eu acho */}


        System.out.println("========== BAYERN PLAYER PAYCHECK ==========");
        System.out.println(" ");
        System.out.println("Salário mensal: €" + salario);
        System.out.println("Bônus por gol: €" + bonusPerGoal);
        System.out.println("Gols marcados: " + gols);
        System.out.println("Recebeu multa? " + tomouMulta);
        System.out.println("Valor da multa: " + multa );
        System.out.println(" ");
        System.out.println("========== CONTRACHEQUE ==========");
        System.out.println(" ");
        System.out.println("Salário base: €" + salario);
        System.out.println("Bônus total: €" + bonusPerGoal*gols);
        //tambem podia calcular o bonus total antes como variavel separada, mas nesse caso n precisa
        System.out.println("Multas: -€" + multa);
        System.out.println(" ");

        double salarioFinal = salario + (bonusPerGoal*gols) - multa;
        System.out.println("SALÁRIO FINAL: €" + salarioFinal);










    }
}

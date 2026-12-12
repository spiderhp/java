import java.util.Scanner;

public class weightconverter {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Weight Converter =====");

        System.out.println("1- KG -> LBs");
        System.out.println("2- LBs -> KG");
        System.out.print("Selecione a opção desejada: ");
        int selecionado = scanner.nextInt();
        scanner.nextLine(); // pa n ficar bugado

        while (selecionado != 1 && selecionado != 2) {
            System.out.println("1- KG -> LBs");
            System.out.println("2- LBs -> KG");
            System.out.print("Digite uma opção válida: ");
            selecionado = scanner.nextInt();
            scanner.nextLine(); // pa n ficar bugado
        }

        double peso;
        if (selecionado == 1){
            System.out.print("Digite o peso em KG: ");
            peso = scanner.nextDouble();
            while (peso <= 0){
                System.out.print("Digite um peso válido [KG]: ");
                peso = scanner.nextDouble();
            }

            double pesoFinal = peso * 2.20462;
            System.out.printf("%.2f kg é igual a %.2f lbs", peso, pesoFinal);
        }
        else {
            System.out.print("Digite o peso em LBs: ");
            peso = scanner.nextDouble();
            while (peso <= 0){
                System.out.print("Digite um peso válido [LBs]: ");
                peso = scanner.nextDouble();
            }
            double pesoFinal = peso * 0.453592;
            System.out.printf("%.2f lbs é igual a %.2f kg", peso, pesoFinal);
        }


    }
}

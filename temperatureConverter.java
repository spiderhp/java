import java.util.Scanner;

public class temperatureConverter {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== Temperature Converter ====");
        System.out.println("1- Celsius -> Fahrenheit");
        System.out.println("2- Fahrenheit -> Celsius");
        System.out.print("Selecione a opção desejada: ");
        int selecionado = scanner.nextInt();
        scanner.nextLine();

        while (selecionado != 1 && selecionado != 2) {

            System.out.println("1- Celsius -> Fahrenheit");
            System.out.println("2- Fahrenheit -> Celsius");
            System.out.print("Selecione uma opção válida: ");
            selecionado = scanner.nextInt();
            scanner.nextLine();
        }

        double temp;
        double neuTemp;

        if (selecionado==1){
            System.out.print("Digite a temperatura em Celsius: ");
            temp = scanner.nextDouble();

            neuTemp = (temp*9)/5 +32;
            System.out.printf("%.1f °C equivale à %.1f °F.", temp, neuTemp);
        }
        else {
            System.out.print("Digite a temperatura em Fahrenheit: ");
            temp = scanner.nextDouble();

            neuTemp = (temp - 32) * 5 / 9;
            System.out.printf("%.1f °F equivale à %.1f °C.", temp, neuTemp);
        }





    }
}

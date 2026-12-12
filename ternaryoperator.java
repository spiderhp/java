import java.util.Scanner;

public class ternaryoperator {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Obs: digite sua nota em uma escala de 0-100");
        int primeiroBimestre;
        int segundoBimestre;
        int terceiroBimestre;
        int quartoBimestre;


        System.out.print("Qual foi sua nota no primeiro bimestre? ");
        primeiroBimestre = scanner.nextInt();
        while (primeiroBimestre < 0 || primeiroBimestre > 100) {
            System.out.println("Alerta guloso, digite uma nota válida [0-100]");
            System.out.print("Qual foi sua nota no primeiro bimestre? ");
            primeiroBimestre = scanner.nextInt();
        }

        System.out.print("Qual foi sua nota no segundo bimestre? ");
        segundoBimestre = scanner.nextInt();
        while (segundoBimestre < 0 || segundoBimestre > 100) {
            System.out.println("Alerta guloso, digite uma nota válida [0-100]");
            System.out.print("Qual foi sua nota no segundo bimestre? ");
            segundoBimestre = scanner.nextInt();
        }

        System.out.print("Qual foi sua nota no terceiro bimestre? ");
        terceiroBimestre = scanner.nextInt();
        while (terceiroBimestre < 0 || terceiroBimestre > 100) {
            System.out.println("Alerta guloso, digite uma nota válida [0-100]");
            System.out.print("Qual foi sua nota no terceiro bimestre? ");
            terceiroBimestre = scanner.nextInt();
        }

        System.out.print("Qual foi sua nota no quarto bimestre? ");
        quartoBimestre = scanner.nextInt();
        while (quartoBimestre < 0 || quartoBimestre > 100) {
            System.out.println("Alerta guloso, digite uma nota válida [0-100]");
            System.out.print("Qual foi sua nota no quarto bimestre? ");
            quartoBimestre = scanner.nextInt();
        }

        double mediaTotal = (double) (primeiroBimestre + segundoBimestre + terceiroBimestre + quartoBimestre) /4;


        scanner.close();

        if (mediaTotal == 0.0) {
            System.out.println("🤡🤡🤡🤡");
        }

        String resultado = (mediaTotal >= 65) ? "Você passou de ano!" : "Você reprovou de ano...";
        System.out.println(resultado);
        System.out.printf("Sua média: %.2f ", mediaTotal);





    }
}

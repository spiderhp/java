import java.util.Scanner;

public class ForLoop {
    public static void main (String[] args) throws InterruptedException{

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int start = scanner.nextInt();
        scanner.close();

        for (int i = start; i > 0; i--){

            System.out.println(i);
            Thread.sleep(0,5);
        }
        System.out.println("sikiseven");



    }
}

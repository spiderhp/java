import java.util.Scanner;

public class substrings {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu email: ");
        String email = scanner.nextLine();
        scanner.close();
        // if
        System.out.println(email.substring(0, email.indexOf("@")));
        System.out.println(email.substring(email.indexOf("@")));



    }
}

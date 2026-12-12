import java.util.Random;

public class randomnumbers {
    public static void main (String[] args) {

        Random random = new Random();

        int number = random.nextInt(0,100);
        int number2 = random.nextInt(100,1000);
        int number3 = random.nextInt(1000,10001);
        int total = number + number2 + number3;
        boolean isEven;
        if (total % 2 == 0) {
            isEven = true;
        }
        else { isEven = false;}

        System.out.println(number);
        System.out.println(number2);
        System.out.println(number3);
        System.out.println("Total: " + total);
        if (isEven) {
            System.out.println("O total é par");
        }
        else {
            System.out.println("O total é impar");
        }
    }
}

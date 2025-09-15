import java.util.Scanner;

public class theaterKiosk {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String trash = "";

        System.out.println("Enter your age: ");

        if (in.hasNextInt()) {
            int age = in.nextInt();

            if (age >= 21) {
                System.out.println("You get a wristband!");
            }
        }
    }
}
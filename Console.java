import java.util.InputMismatchException;
import java.util.Scanner;

public class Console {
    static Scanner scanner = new Scanner(System.in);
    public static float readInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextFloat();
    }

    public static float readInput(String prompt, int lowLimit, int highLimit,String errorMessage ) {
        Float input;
        while (true) {
            System.out.print(prompt);

            try {
                input = scanner.nextFloat();

                if (input >= lowLimit && input <= highLimit)
                    break;

                System.out.print(errorMessage);
            } catch (InputMismatchException e) {
                System.out.println("Nederīga ievade. Lūdzu, ievadiet skaitli.");
                scanner.next(); // Consume the invalid input
            }
        }

        return input;
    }
}
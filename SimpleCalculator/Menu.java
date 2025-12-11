package SimpleCalculator;

import java.util.Scanner;

public class Menu {

    private Scanner scanner = new Scanner(System.in);

    public int showMenu() {
        System.out.println("**** SIMPLE CALCULATOR ****");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
        return scanner.nextInt();
    }

    public float getNumber(String prompt) {
        System.out.print(prompt);
        return scanner.nextFloat();
    }

    public void closeScanner() {
        scanner.close();
    }

}

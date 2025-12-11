package SimpleCalculator;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Menu menu = new Menu();

        boolean exit = false;

        while (!exit) {
            int choice = menu.showMenu();

            switch (choice) {
                case 1 -> {
                    float a = menu.getNumber("Enter first number: ");
                    float b = menu.getNumber("Enter second number: ");
                    System.out.println("Result: " + calculator.add(a, b));
                }
                case 2 -> {
                    float a = menu.getNumber("Enter first number: ");
                    float b = menu.getNumber("Enter second number: ");
                    System.out.println("Result: " + calculator.subtract(a, b));
                }
                case 3 -> {
                    float a = menu.getNumber("Enter first number: ");
                    float b = menu.getNumber("Enter second number: ");
                    System.out.println("Result: " + calculator.multiply(a, b));
                }
                case 4 -> {
                    float a = menu.getNumber("Enter first number: ");
                    float b = menu.getNumber("Enter second number: ");
                    try {
                        System.out.println("Result: " + calculator.divide(a, b));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 5 -> {
                    System.out.println("Exiting...");
                    exit = true;
                }
                default -> System.out.println("Invalid option! Try again.");
            }
            System.out.println();
        }

        menu.closeScanner();
    }
}

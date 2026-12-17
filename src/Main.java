import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        showMenu();
        System.out.print("Choose an operation from the list: ");
        int operation = operation(scanner);

        while (operation != 9) {

            if (operation < 1 || operation > 8) {
                System.out.println("Invalid operation...");
            } else {

                double a = 0;
                double b = 0;

                if (operation <= 6) {
                    System.out.print("Enter number 1: ");
                    a = getValidNumber(scanner);

                    System.out.print("Enter number 2: ");
                    b = getValidNumber(scanner);

                } else if (operation == 7 || operation == 8) {
                    System.out.print("Enter number: ");
                    a = getValidNumber(scanner);
                }

                switch (operation) {
                    case 1:
                        System.out.println("Addition...");
                        System.out.printf("The answer is: %.2f%n", addition(a, b));
                        break;

                    case 2:
                        System.out.println("Subtraction...");
                        System.out.printf("The answer is: %.2f%n", subtraction(a, b));
                        break;

                    case 3:
                        System.out.println("Multiplication...");
                        System.out.printf("The answer is: %.2f%n", multiplication(a, b));
                        break;

                    case 4:
                        if (b == 0) {
                            while (b == 0) {
                                System.out.println("Error: Division by zero is not allowed!");
                                System.out.print("Enter number 2 again: ");
                                b = getValidNumber(scanner);
                            }
                        }

                        System.out.println("Division...");
                        System.out.printf("The answer is: %.2f%n", division(a, b));
                        break;

                    case 5:
                        if (b == 0) {
                            while (b == 0) {
                                System.out.println("Error: Division by zero is not allowed!");
                                System.out.print("Enter number 2 again: ");
                                b = getValidNumber(scanner);
                            }
                        }

                        System.out.println("Modulo (Remainder)...");
                        System.out.printf("The answer is: %.2f%n", modulo(a, b));
                        break;

                    case 6:
                        System.out.println("Exponentiation (Power)...");
                        System.out.printf("The answer is: %.2f%n", exponentiation(a, b));
                        break;

                    case 7:
                        if (a < 0) {
                            while (a < 0) {
                                System.out.println("Error: Negative numbers are not allowed!");
                                System.out.print("Enter number again: ");
                                a = getValidNumber(scanner);
                            }
                        }

                        System.out.println("Square Root...");
                        System.out.printf("The answer is: %.2f%n", squareRoot(a));
                        break;

                    case 8:
                        System.out.println("Absolute Value...");
                        System.out.printf("The answer is: %.2f%n", absoluteValue(a));
                        break;
                }
            }

            System.out.println();
            showMenu();

            System.out.print("Choose an operation from the list: ");
            operation = operation(scanner);
        }

        System.out.println();
        System.out.println("Thank you for using Dayana's Basic Calculator!");
        System.out.println("Exiting...");

        scanner.close();
    }

    public static void showMenu() {
        System.out.println("**Dayana's Basic Calculator**");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Modulo (Remainder)");
        System.out.println("6. Exponentiation (Power)");
        System.out.println("7. Square Root");
        System.out.println("8. Absolute Value");
        System.out.println("9. Exit");
        System.out.println();
    }

    public static int operation(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number! Try again: ");
            }
        }
    }

    public static double getValidNumber(Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number! Try again: ");
            }
        }
    }

    public static double addition(double a, double b) {
        return a + b;
    }

    public static double subtraction(double a, double b) {
        return a - b;
    }

    public static double multiplication(double a, double b) {
        return a * b;
    }

    public static double division(double a, double b) {
        return a / b;
    }

    public static double modulo(double a, double b) {
        return a % b;
    }

    public static double exponentiation(double a, double b) {
        return Math.pow(a, b);
    }

    public static double squareRoot(double a) {
        return Math.sqrt(a);
    }

    public static double absoluteValue(double a) {
        return Math.abs(a);
    }
}

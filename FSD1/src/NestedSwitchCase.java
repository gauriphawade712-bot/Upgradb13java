import java.util.Scanner;

public class NestedSwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Choice");
        System.out.println("1. Burger");
        System.out.println("2. Pizza");
        System.out.print("Enter your Choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Choose Ascent");
                System.out.println("1. Veg");
                System.out.println("2. Non Veg");
                System.out.print("Enter your Choice: ");
                int burgerType = sc.nextInt();

                switch (burgerType) {
                    case 1:
                        System.out.println("Choose Size");
                        System.out.println("1. Small Size");
                        System.out.println("2. Medium Size");
                        System.out.println("3. Large Size");
                        System.out.print("Enter your Choice: ");
                        int pizzaSize = sc.nextInt();

                        switch (pizzaSize) {
                            case 1:
                                System.out.println("Small Size Veg burger");
                                break;
                            case 2:
                                System.out.println("Medium Size Veg burger");
                                break;
                            case 3:
                                System.out.println("Large Size Veg burger");
                                break;
                            default:
                                System.out.println("Invalid Input");
                        }
                        break;

                    case 2:
                        System.out.println("Choose Size");
                        System.out.println("1. Small Size");
                        System.out.println("2. Medium Size");
                        System.out.println("3. Large Size");
                        System.out.print("Enter your Choice: ");
                        pizzaSize = sc.nextInt();

                        switch (pizzaSize) {
                            case 1:
                                System.out.println("Small Size Non-Veg burger");
                                break;
                            case 2:
                                System.out.println("Medium Size Non-Veg burger");
                                break;
                            case 3:
                                System.out.println("Large Size Non-Veg burger");
                                break;
                            default:
                                System.out.println("Invalid Input");
                        }
                        break;

                    default:
                        System.out.println("Invalid Input");
                }
                break;


            case 2:
                System.out.println("Choose Ascent");
                System.out.println("1. Veg");
                System.out.println("2. Non Veg");
                System.out.print("Enter your Choice: ");
                int pizzaType = sc.nextInt();

                switch (pizzaType) {
                    case 1:
                        System.out.println("Choose Size");
                        System.out.println("1. Small Size");
                        System.out.println("2. Medium Size");
                        System.out.println("3. Large Size");
                        System.out.print("Enter your Choice: ");
                        int pizzaSize = sc.nextInt();

                        switch (pizzaSize) {
                            case 1:
                                System.out.println("Small Size Veg Pizza");
                                break;
                            case 2:
                                System.out.println("Medium Size Veg Pizza");
                                break;
                            case 3:
                                System.out.println("Large Size Veg Pizza");
                                break;
                            default:
                                System.out.println("Invalid Input");
                        }
                        break;

                    case 2:
                        System.out.println("Choose Size");
                        System.out.println("1. Small Size");
                        System.out.println("2. Medium Size");
                        System.out.println("3. Large Size");
                        System.out.print("Enter your Choice: ");
                        pizzaSize = sc.nextInt();

                        switch (pizzaSize) {
                            case 1:
                                System.out.println("Small Size Non-Veg Pizza");
                                break;
                            case 2:
                                System.out.println("Medium Size Non-Veg Pizza");
                                break;
                            case 3:
                                System.out.println("Large Size Non-Veg Pizza");
                                break;
                            default:
                                System.out.println("Invalid Input");
                        }
                        break;

                    default:
                        System.out.println("Invalid Input");
                }
                break;

            default:
                System.out.println("Invalid Main Choice");
        }

        sc.close();
    }
}

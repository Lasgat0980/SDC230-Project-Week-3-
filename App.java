/*********************************************************
 * Name: Lastazia Dickens
 * Date: 04/23/2026
 * Assignment: SDC230 Project Week 3 - Calculation Memory
 * Description: Main application handling user interface, 
 * menu looping, and formatted memory management.
 *********************************************************/
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CalculationMemory myMem = new CalculationMemory();
        boolean running = true;

        // Print a Header Line
        System.out.println("Project Week 3 - Memory Management - Lastazia Dickens");
        System.out.println();

        // Welcome Message  and App Instructions
        System.out.println("WELCOME TO THE DICKENS MATH-PRO v3.0");
        System.out.println("Manage your single-value memory or a collection of up to 10 integers.");
        System.out.println();

        while (running) {
            System.out.println("MAIN MENU:");
            System.out.println("1. Single Value Memory (Store/Retrieve/Clear)");
            System.out.println("2. Integer Collection (Add/Remove/Display/Calculate)");
            System.out.println("3. Exit");
            System.out.print("Selection: ");
            
            // Validate input to ensure it is an integer
            if (input.hasNextInt()) {
                int choice = input.nextInt();

                if (choice == 3) {
                    running = false;
                } else if (choice == 1) {
                    handleSingle(input, myMem);
                } else if (choice == 2) {
                    handleCollection(input, myMem);
                } else {
                    System.out.println("Invalid selection. Please try again.");
                }
            } else {
                System.out.println("Error: Please enter a numeric choice.");
                input.next(); // Clear invalid input
            }
        }

        // Display the Closing Message and exit the program
        System.out.println("\nThank you for using the Dickens Math-Pro!");
        System.out.println("The Bunker is SAFE! Goodbye!");
        input.close();
    }

    private static void handleSingle(Scanner input, CalculationMemory mem) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- SINGLE MEMORY ---");
            System.out.println("1. Store Value  2. Retrieve  3. Clear  4. Back to Main Menu");
            System.out.print("Selection: ");
            int selection = input.nextInt();

            if (selection== 1) {
                System.out.print("Enter number to store: ");
                mem.storeValue(input.nextDouble());
                System.out.println("Value stored.");
            } else if (selection == 2) {
                // Format is 3 decimal places for retrieved value
                System.out.printf("Stored Value: %.3f%n", mem.retrieveValue());
            } else if (selection== 3) {
                mem.clearValue();
                System.out.println("Memory cleared.");
            } else if (selection == 4) {
                back = true;
            }
        }
    }

    private static void handleCollection(Scanner input, CalculationMemory mem) {
        boolean back = false;
        // The while loop keeps the user in this submenu until they choose 'Back to Main Menu'
        while (!back) {
            System.out.println("COLLECTION (Max 10)");
            System.out.println("1. Add  2. Remove  3. Display  4. Sum/Avg/Diff  5. Back to Main Menu");
            System.out.print("Selection: ");
            int selChoice = input.nextInt();

            switch (selChoice) {
                case 1:
                    System.out.print("Enter integer: ");
                    if (!mem.addValue(input.nextInt())) {
                        System.out.println("Max Limit Reached");
                    } else {
                        System.out.println("Value added to collection.");
                    }
                    break;
                case 2:
                    mem.displayCollection();
                    System.out.print("Enter index to remove: ");
                    mem.removeValue(input.nextInt());
                    break;
                case 3:
                    mem.displayCollection();
                    break;
                case 4:
                    System.out.println("Sum: " + mem.getSum());
                    // Formatted 3 decimal places for Average
                    System.out.printf("Average: %.3f%n", mem.getAverage());
                    System.out.println("Difference (1st and Last): " + mem.getDifferenceFirstandLast());
                    break;
                case 5:
                    back = true; // Exits the loop and returns to Main Menu
                    break;
                default:
                    System.out.println("Invalid selection.");
            }
        }
    }
}


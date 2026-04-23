/*********************************************************
 * Name: Lastazia Dickens
 * Date: 04/17/2026
 * Assignment: SDC230 Project Week 3 - Modular Calculator
 * Description: An upgraded logic class that handles list-based 
 * math operations, error handling, and formatting.
 *********************************************************/
import java.util.ArrayList;

public class Calculator {

    // Addition: Sums all numbers in the list
    public double add(ArrayList<Double> numbers) {
        double sum = 0;
        for (double num : numbers) {
            sum += num;
        }
        return sum;
    }

    // Subtraction: Starts with the first number and subtracts the rest
    public double subtract(ArrayList<Double> numbers) {
        if (numbers.isEmpty()) return 0;
        double result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            result -= numbers.get(i);
        }
        return result;
    }

    // Multiplication: Multiplies all numbers in the list
    public double multiply(ArrayList<Double> numbers) {
        if (numbers.isEmpty()) return 0;
        double result = 1;
        for (double num : numbers) {
            result *= num;
        }
        return result;
    }

    // Division: Divides the first number by each subsequent number
    // Includes a check to prevent crashes from division by zero
    public double divide(ArrayList<Double> numbers) {
        if (numbers.isEmpty()) return 0;
        double result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i) == 0) {
                System.out.println("ERROR: Division by zero attempted.");
                return 0.0;
            }
            result /= numbers.get(i);
        }
        return result;
    }

    // Formatted Output 
    public void printFormattedResult(String label, double value) {
        System.out.printf("%s: %.3f%n", label, value);
    }
}
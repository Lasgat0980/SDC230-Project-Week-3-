/*********************************************************
 * Name: Lastazia Dickens
 * Date: 04/23/2026
 * Assignment: SDC230 Project Week 3 - Calculation Memory
 * Description: Class handling single-value storage and allows a user to enter 
 * 10 integers to perform statistical functions.
 */
import java.util.ArrayList;


public class CalculationMemory {
    private double singleValue = 0.0;
    private ArrayList<Integer> collection = new ArrayList<>();
    private final int maximumSize = 10;

    // Stores single values
    public void storeValue(double val) { this.singleValue = val; }
    public double retrieveValue() { return this.singleValue; }
    public void clearValue() { this.singleValue = 0.0; }

    //Stores a collection of values
    public boolean addValue(int val) {
        if (collection.size() < maximumSize) {
            collection.add(val);
            return true;
        }
        return false;
    }

    public void removeValue(int index) {
        if (index >= 0 && index < collection.size()) {
            collection.remove(index);
        } else {
            System.out.println("Invalid index.");
        }
    }

    public void displayCollection() {
        System.out.println("Collection: " + collection);
        System.out.println("Current Count: " + collection.size());
    }

    public int getSum() {
        int sum = 0;
        for (int val : collection) sum += val;
        return sum;
    }

    public double getAverage() {
        if (collection.isEmpty()) return 0.0;
        return (double) getSum() / collection.size();
    }

    public int getDifferenceFirstandLast() {
        if (collection.size() < 2) return 0;
        return collection.get(0) - collection.get(collection.size() - 1);
    }
}
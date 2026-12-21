package uk.ac.westminster.products_api.tutorial0;

// Tutorial 0, Activity 2: variables of different types and a method that returns a value
public class Recap {

    public static void main(String[] args) {
        String item = "Notebook";
        int quantity = 4;
        double unitPrice = 2.75;
        boolean available = true;

        double total = totalPrice(quantity, unitPrice);

        System.out.println(quantity + " x " + item + " costs " + total);
        System.out.println("Available: " + available);
    }

    // returns double because an int would lose the pence
    static double totalPrice(int quantity, double unitPrice) {
        return quantity * unitPrice;
    }
}

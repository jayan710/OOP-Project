package uk.ac.westminster.products_api.tutorial0;

// Tutorial 0, Activity 3: looping over parallel arrays with a running total and a condition
public class PriceList {

    public static void main(String[] args) {
        String[] names = {"Headphones", "Laptop", "HDMI Cable", "Office Chair"};
        double[] prices = {59.99, 649.00, 6.50, 129.50};

        double total = 0;

        // < and not <=, because the last valid index is length - 1
        for (int i = 0; i < names.length; i++) {
            String band;
            if (prices[i] > 100) {
                band = "premium";
            } else {
                band = "standard";
            }
            System.out.println(names[i] + ": " + prices[i] + " (" + band + ")");
            total += prices[i];
        }

        System.out.println("Total: " + total);
    }
}

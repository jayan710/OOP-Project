package uk.ac.westminster.products_api.tutorial0;

// Tutorial 0, Activities 4 and 5: one object replaces the two parallel arrays
public class CatalogueItem {

    private final String name;
    private final double price;

    public CatalogueItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // the object decides its own band, so callers do not repeat the rule
    public String describe() {
        String band = price > 100 ? "premium" : "standard";
        return name + ": " + price + " (" + band + ")";
    }
}

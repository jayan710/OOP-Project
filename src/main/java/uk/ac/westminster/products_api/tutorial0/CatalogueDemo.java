package uk.ac.westminster.products_api.tutorial0;

// Tutorial 0, Activities 4 and 5: an array of objects and finding the most expensive one
public class CatalogueDemo {

    public static void main(String[] args) {
        CatalogueItem[] items = {
                new CatalogueItem("Headphones", 59.99),
                new CatalogueItem("Laptop", 649.00),
                new CatalogueItem("HDMI Cable", 6.50),
                new CatalogueItem("Office Chair", 129.50)
        };

        double total = 0;
        for (CatalogueItem item : items) {
            System.out.println(item.describe());
            total += item.getPrice();
        }

        System.out.println("Total: " + total);
        System.out.println("Most expensive: " + mostExpensive(items).getName());
    }

    // expects at least one item
    static CatalogueItem mostExpensive(CatalogueItem[] items) {
        CatalogueItem best = items[0];
        for (CatalogueItem item : items) {
            if (item.getPrice() > best.getPrice()) {
                best = item;
            }
        }
        return best;
    }
}

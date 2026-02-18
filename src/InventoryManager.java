import java.util.HashMap;
import java.util.Map;

public class InventoryManager {
    private Map<Integer, Product> productMap;

    // Constructor
    public InventoryManager() {
        productMap = new HashMap<>();
    }

    // Add product
    public void addProduct(Product product) {
        if (productMap.containsKey(product.getProductId())) {
            System.out.println("Product with this ID already exists.");
        } else {
            productMap.put(product.getProductId(), product);
            System.out.println("Product added successfully.");
        }
    }

    // Display all products
    public void displayAllProducts() {
        if (productMap.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        for (Product product : productMap.values()) {
            product.displayProduct();
        }
    }

    public Product getProduct(int productId) {
        Product product = productMap.get(productId);

        if (product == null) {
            throw new IllegalArgumentException("Invalid product ID.");
        }

        return product;
    }


    // Update product quantity
    public void updateProductQuantity(int productId, int newQuantity) {
        Product product = productMap.get(productId);

        if (product == null) {
            throw new IllegalArgumentException("Invalid product ID.");
        }

        product.setQuantity(newQuantity);
        System.out.println("Quantity updated successfully.");
    }

    // Show low stock products (quantity < 5)
    public void showLowStockProducts() {
        boolean found = false;

        for (Product product : productMap.values()) {
            if (product.getQuantity() < 5) {
                product.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low stock products.");
        }
    }
}

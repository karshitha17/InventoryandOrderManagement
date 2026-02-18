import java.time.LocalDate;

public class PerishableProduct extends Product{
    private LocalDate expiryDate;
    private StorageType storageType;

    public PerishableProduct(int productId, String name, double price, int quantity,
                             LocalDate expiryDate, StorageType storageType) {

        // Call parent constructor
        super(productId, name, price, quantity);

        this.expiryDate = expiryDate;
        this.storageType = storageType;
    }

    // Getter methods
    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public StorageType getStorageType() {
        return storageType;
    }

    @Override
    public void displayProduct() {
        super.displayProduct(); // call parent method

        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Storage Type: " + storageType);
        System.out.println("---------------------------");
    }
}

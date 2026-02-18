public class Order {
    private int orderId;
    private int productId;
    private int orderQuantity;
    private int totalAmount;

    public Order(int orderId, Product product, int orderQuantity,
                 double discountPercentage) throws InsufficientStockException {

        this.orderId = orderId;
        this.productId = product.getProductId();

        // Validate order quantity
        if (orderQuantity <= 0) {
            throw new IllegalArgumentException("Order quantity must be greater than zero.");
        }

        // Check stock
        if (orderQuantity > product.getQuantity()) {
            throw new InsufficientStockException("Insufficient stock available.");
        }

        this.orderQuantity = orderQuantity;

        double originalAmount = product.getPrice() * orderQuantity;
        double discountAmount = originalAmount * discountPercentage / 100;
        double finalAmount = originalAmount - discountAmount;

        this.totalAmount = (int) finalAmount;

        // Reduce stock
        product.setQuantity(product.getQuantity() - orderQuantity);

        System.out.println("Order placed successfully.");
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Product ID: " + productId);
        System.out.println("Order Quantity: " + orderQuantity);
        System.out.println("Final Amount (int): " + totalAmount);
        System.out.println("---------------------------");
    }
}


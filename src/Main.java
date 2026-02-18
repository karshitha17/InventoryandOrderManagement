import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();

        while (true) {

            System.out.println("\n===== Welcome to Inventory Management System =====");
            System.out.println("1. Add Product");
            System.out.println("2. Add Perishable Product");
            System.out.println("3. Display Inventory");
            System.out.println("4. Place Order");
            System.out.println("5. Show Low Stock Products");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter Product ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Price: ");
                        double price = scanner.nextDouble();

                        System.out.print("Enter Quantity: ");
                        int quantity = scanner.nextInt();

                        Product product = new Product(id, name, price, quantity);
                        manager.addProduct(product);
                        break;

                    case 2:
                        System.out.print("Enter Product ID: ");
                        int pid = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Name: ");
                        String pname = scanner.nextLine();

                        System.out.print("Enter Price: ");
                        double pprice = scanner.nextDouble();

                        System.out.print("Enter Quantity: ");
                        int pquantity = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Expiry Year: ");
                        int year = scanner.nextInt();
                        System.out.print("Enter Expiry Month: ");
                        int month = scanner.nextInt();
                        System.out.print("Enter Expiry Day: ");
                        int day = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Storage Type (COLD/DRY): ");
                        StorageType storage = StorageType.valueOf(scanner.nextLine().toUpperCase());

                        PerishableProduct perishable = new PerishableProduct(
                                pid, pname, pprice, pquantity,
                                LocalDate.of(year, month, day),
                                storage
                        );

                        manager.addProduct(perishable);
                        break;

                    case 3:
                        manager.displayAllProducts();
                        break;

                    case 4:
                        System.out.print("Enter Product ID: ");
                        int orderProductId = scanner.nextInt();

                        System.out.print("Enter Order Quantity: ");
                        int orderQty = scanner.nextInt();

                        System.out.print("Enter Discount Percentage: ");
                        double discount = scanner.nextDouble();

                        Product orderProduct = manager.getProduct(orderProductId);

                        Order order = new Order(1, orderProduct, orderQty, discount);
                        order.displayOrder();
                        break;

                    case 5:
                        manager.showLowStockProducts();
                        break;

                    case 6:
                        System.out.println("Exiting system... Thank you!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (InsufficientStockException e) {
                System.out.println("Order Failed: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Input: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
            }
        }
    }
}


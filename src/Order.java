public class Order {
    private static int orderCounter = 0;
    private int orderId;
    private String productName;
    private double amount;

    static {
        System.out.println("--- SMARTSTORE SYSTEM STARTED ---");
        System.out.println("--- Welcome! ---");
    }

    {
        orderCounter++;
        this.orderId = orderCounter;
        System.out.println("New order confirmed, barcode is being generated...");
        System.out.println("Order ID: " + orderId);
    }

    public Order(String productName, double amount) {
        this.productName = productName;
        this.amount = amount;
    }

    public void displayOrderInfo() {
        System.out.println("Order #" + orderId + ": " + productName + " - " + amount + " AZN");
    }
}
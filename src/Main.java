public class Main {
    public static void main(String[] args) {
        System.out.println("\n=== SMARTSTORE ONLINE SHOPPING SYSTEM ===\n");

        System.out.println("--- PRODUCTS ---");

        Phone iphone = new Phone("iPhone 15 Pro", 2500.0, 3650);
        Phone samsung = new Phone("Samsung Galaxy S24", 2200.0, 15, 4000);

        Laptop macbook = new Laptop("MacBook Pro", 3500.0, 16);
        Laptop dell = new Laptop("Dell XPS", 2800.0, 10, 32);

        System.out.println("\n1. " + iphone.name + " - " + iphone.price + " AZN (Battery: " + iphone.getBatteryCapacity() + " mAh)");
        System.out.println("2. " + samsung.name + " - " + samsung.price + " AZN (Discount: " + samsung.discountPercentage + "%, Battery: " + samsung.getBatteryCapacity() + " mAh)");
        System.out.println("3. " + macbook.name + " - " + macbook.price + " AZN (RAM: " + macbook.getRam() + " GB)");
        System.out.println("4. " + dell.name + " - " + dell.price + " AZN (Discount: " + dell.discountPercentage + "%, RAM: " + dell.getRam() + " GB)");

        System.out.println("\n--- PAYMENT CALCULATIONS ---");
        Cashier cashier = new Cashier();

        System.out.println("\nFull payment:");
        cashier.calculatePayment(iphone.getDiscountedPrice());

        System.out.println("\nInstallment payment (6 months):");
        cashier.calculatePayment(macbook.getDiscountedPrice(), 6);

        System.out.println("\nInstallment payment (12 months):");
        cashier.calculatePayment(dell.getDiscountedPrice(), 12);

        System.out.println("\n--- ORDERS ---");
        Order order1 = new Order(iphone.name, iphone.getDiscountedPrice());
        order1.displayOrderInfo();

        Order order2 = new Order(macbook.name, macbook.getDiscountedPrice());
        order2.displayOrderInfo();

        Order order3 = new Order(dell.name, dell.getDiscountedPrice());
        order3.displayOrderInfo();

        System.out.println("\n--- RECEIPT PRINTING ---");
        ReceiptGenerator receipt = new ReceiptGenerator();

        receipt.createReceipt(iphone.name, iphone.price, iphone.discountPercentage);
        receipt.printReceipt();

        receipt.createReceipt(macbook.name, macbook.price, macbook.discountPercentage);
        receipt.printReceipt();

        receipt.createReceipt(dell.name, dell.price, dell.discountPercentage);
        receipt.printReceipt();

        System.out.println("\n--- ADDITIONAL RECEIPT INFORMATION ---");
        receipt.clearReceipt();
        receipt.addToReceipt("Report: Daily sales");
        receipt.addToReceipt("Total products: 3 items");
        receipt.addToReceipt("Total amount: " + (iphone.getDiscountedPrice() + macbook.getDiscountedPrice() + dell.getDiscountedPrice()) + " AZN");
        receipt.printReceipt();

        System.out.println("\n=== EXIT ===");
    }
}
public class ReceiptGenerator {
    private StringBuilder receipt;

    public ReceiptGenerator() {
        receipt = new StringBuilder();
    }

    public void createReceipt(String productName, double price, int discount) {
        receipt.append("====================\n");
        receipt.append("      SMARTSTORE     \n");
        receipt.append("    RECEIPT #" + System.currentTimeMillis() % 10000 + "\n");
        receipt.append("====================\n");
        receipt.append("Product: ").append(productName).append("\n");
        receipt.append("Price: ").append(price).append(" AZN\n");

        if (discount > 0) {
            double discountedPrice = price - (price * discount / 100.0);
            receipt.append("Discount: ").append(discount).append("%\n");
            receipt.append("Discounted price: ").append(String.format("%.2f", discountedPrice)).append(" AZN\n");
        }

        receipt.append("Date: ").append(new java.util.Date()).append("\n");
        receipt.append("====================\n");
        receipt.append("   THANK YOU     \n");
        receipt.append("====================\n");
    }

    public void addToReceipt(String text) {
        receipt.append(text).append("\n");
    }

    public void printReceipt() {
        System.out.println(receipt.toString());
    }

    public void clearReceipt() {
        receipt.setLength(0);
    }
}
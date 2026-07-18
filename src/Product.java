public class Product {
    protected String name;
    protected double price;
    protected int discountPercentage;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.discountPercentage = 0;
    }

    public Product(String name, double price, int discountPercentage) {
        this.name = name;
        this.price = price;
        this.discountPercentage = discountPercentage;
    }

    public double getDiscountedPrice() {
        return price - (price * discountPercentage / 100.0);
    }

    public void display() {
        System.out.println("Product: " + name);
        System.out.println("Price: " + price + " AZN");
        if (discountPercentage > 0) {
            System.out.println("Discount: " + discountPercentage + "%");
            System.out.println("Discounted price: " + getDiscountedPrice() + " AZN");
        }
    }
}
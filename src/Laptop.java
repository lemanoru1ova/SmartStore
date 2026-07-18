public class Laptop extends Product {
    private int ram; // GB

    public Laptop(String name, double price, int ram) {
        super(name, price);
        this.ram = ram;
    }

    public Laptop(String name, double price, int discountPercentage, int ram) {
        super(name, price, discountPercentage);
        this.ram = ram;
    }

    public int getRam() {
        return ram;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("RAM: " + ram + " GB");
    }
}